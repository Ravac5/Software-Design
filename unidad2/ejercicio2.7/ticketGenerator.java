import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ticketGenerator {
    private static final class Holder {
        private static final ticketGenerator INSTANCE = new ticketGenerator();
    }

    private int lastNumber = 0;
    private final List<ticket> history = new ArrayList<>();
    private final Object lock = new Object();

    private ticketGenerator() {
    }

    public static ticketGenerator getInstance() {
        return Holder.INSTANCE;
    }

    public ticket requestNumber(String terminalId) {
        if (terminalId == null || terminalId.trim().isEmpty()) {
            throw new IllegalArgumentException("terminal id must not be empty");
        }

        synchronized (lock) {
            lastNumber++;
            ticket ticket = new ticket(lastNumber, terminalId.trim());
            history.add(ticket);
            return ticket;
        }
    }

    public int getLastNumber() {
        synchronized (lock) {
            return lastNumber;
        }
    }

    public List<ticket> getHistory() {
        synchronized (lock) {
            return Collections.unmodifiableList(new ArrayList<>(history));
        }
    }

    public int getTotalIssued() {
        synchronized (lock) {
            return history.size();
        }
    }
}
