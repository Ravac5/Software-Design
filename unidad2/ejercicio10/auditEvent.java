import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

public final class auditEvent implements Serializable {
    private static final long serialVersionUID = 1L;

    private final long sequence;
    private final Instant timestamp;
    private final String sessionId;
    private final String action;
    private final String previousHash;
    private final String hash;

    public auditEvent(long sequence, Instant timestamp, String sessionId, String action,
                      String previousHash, String hash) {
        this.sequence = sequence;
        this.timestamp = Objects.requireNonNull(timestamp, "timestamp");
        this.sessionId = Objects.requireNonNull(sessionId, "sessionId");
        this.action = Objects.requireNonNull(action, "action");
        this.previousHash = Objects.requireNonNull(previousHash, "previousHash");
        this.hash = Objects.requireNonNull(hash, "hash");
    }

    public long getSequence() {
        return sequence;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getAction() {
        return action;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public String getHash() {
        return hash;
    }

    public String toDisplayString() {
        String shortHash = hash.length() > 12 ? hash.substring(0, 12) + "..." : hash;
        return String.format("#%d | %s | %s | %s | hash=%s",
                sequence, timestamp, sessionId, action, shortHash);
    }

    @Override
    public String toString() {
        return toDisplayString();
    }
}
