import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

public final class securityAudit implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String GENESIS_HASH =
            "0000000000000000000000000000000000000000000000000000000000000000";

    private static final AtomicBoolean CONSTRUCTED = new AtomicBoolean(false);
    private static final securityAudit INSTANCE = new securityAudit();

    private final transient ReentrantLock writeLock = new ReentrantLock();
    private final List<auditEvent> trail = new CopyOnWriteArrayList<>();
    private long sequence = 0;
    private String lastHash = GENESIS_HASH;
    private Instant lastTimestamp = Instant.EPOCH;

    private securityAudit() {
        if (!CONSTRUCTED.compareAndSet(false, true)) {
            throw new IllegalStateException("securityAudit is a singleton; duplicate instance blocked");
        }
    }

    public static securityAudit getInstance() {
        return INSTANCE;
    }

    public auditEvent recordEvent(String sessionId, String action) {
        validate(sessionId, "sessionId");
        validate(action, "action");

        writeLock.lock();
        try {
            long nextSequence = ++sequence;

            Instant timestamp = Instant.now();
            if (!timestamp.isAfter(lastTimestamp)) {
                timestamp = lastTimestamp.plusNanos(1);
            }
            lastTimestamp = timestamp;

            String hash = computeHash(nextSequence, timestamp, sessionId, action, lastHash);
            auditEvent event = new auditEvent(nextSequence, timestamp, sessionId, action, lastHash, hash);

            trail.add(event);
            lastHash = hash;
            return event;
        } finally {
            writeLock.unlock();
        }
    }

    public long getTotalRecords() {
        return trail.size();
    }

    public List<auditEvent> getAuditTrail() {
        return Collections.unmodifiableList(new ArrayList<>(trail));
    }

    public boolean verifyIntegrity() {
        return verifyIntegrity(getAuditTrail());
    }

    private boolean verifyIntegrity(List<auditEvent> snapshot) {
        String expectedPrevious = GENESIS_HASH;
        for (auditEvent event : snapshot) {
            if (!event.getPreviousHash().equals(expectedPrevious)) {
                return false;
            }
            String expectedHash = computeHash(
                    event.getSequence(),
                    event.getTimestamp(),
                    event.getSessionId(),
                    event.getAction(),
                    event.getPreviousHash()
            );
            if (!event.getHash().equals(expectedHash)) {
                return false;
            }
            expectedPrevious = event.getHash();
        }
        return true;
    }

    public void printAuditTrail() {
        List<auditEvent> snapshot = getAuditTrail();
        System.out.println("==================== AUDIT TRAIL ====================");
        for (auditEvent event : snapshot) {
            System.out.println(event);
        }
        System.out.println("-----------------------------------------------------");
        System.out.println("Total records: " + snapshot.size());
        System.out.println("Integrity check: " + (verifyIntegrity(snapshot) ? "VALID" : "TAMPERED"));
        System.out.println("=====================================================");
    }

    private static void validate(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must not be null or blank");
        }
    }

    private static String computeHash(long sequence, Instant timestamp, String sessionId,
                                      String action, String previousHash) {
        String payload = sequence + "|" + timestamp + "|" + sessionId + "|" + action + "|" + previousHash;
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(payload.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(bytes.length * 2);
            for (byte b : bytes) {
                hex.append(Character.forDigit((b >> 4) & 0x0F, 16));
                hex.append(Character.forDigit(b & 0x0F, 16));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("securityAudit is a singleton and cannot be cloned");
    }
}
