import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

public final class reservationManager {
    public static final int TOTAL_SEATS = 10;

    private static final class Holder {
        private static final reservationManager INSTANCE = new reservationManager();
    }

    private final Set<String> reservedMembers = new LinkedHashSet<>();
    private final ReentrantLock lock = new ReentrantLock();

    private reservationManager() {
    }

    public static reservationManager getInstance() {
        return Holder.INSTANCE;
    }

    public reservationResult reserve(String memberId) {
        String normalizedMemberId = normalize(memberId);

        lock.lock();
        try {
            if (reservedMembers.contains(normalizedMemberId)) {
                return reservationResult.DUPLICATE;
            }
            if (reservedMembers.size() >= TOTAL_SEATS) {
                return reservationResult.FULL;
            }
            reservedMembers.add(normalizedMemberId);
            return reservationResult.RESERVED;
        } finally {
            lock.unlock();
        }
    }

    public boolean cancel(String memberId) {
        String normalizedMemberId = normalize(memberId);

        lock.lock();
        try {
            return reservedMembers.remove(normalizedMemberId);
        } finally {
            lock.unlock();
        }
    }

    public List<String> getActiveReservations() {
        lock.lock();
        try {
            return Collections.unmodifiableList(new ArrayList<>(reservedMembers));
        } finally {
            lock.unlock();
        }
    }

    public int getAvailableSeats() {
        lock.lock();
        try {
            return TOTAL_SEATS - reservedMembers.size();
        } finally {
            lock.unlock();
        }
    }

    public boolean isReserved(String memberId) {
        String normalizedMemberId = normalize(memberId);

        lock.lock();
        try {
            return reservedMembers.contains(normalizedMemberId);
        } finally {
            lock.unlock();
        }
    }

    private static String normalize(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("member id must not be empty");
        }
        return memberId.trim();
    }
}
