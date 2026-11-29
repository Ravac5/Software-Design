import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class loan {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final String copyId;
    private final String memberId;
    private final LocalDate date;

    public loan(String copyId, String memberId, LocalDate date) {
        if (copyId == null || copyId.trim().isEmpty()) {
            throw new IllegalArgumentException("copy id must not be empty");
        }
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("member id must not be empty");
        }
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        this.copyId = copyId.trim();
        this.memberId = memberId.trim();
        this.date = date;
    }

    public String getCopyId() {
        return copyId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return copyId + " | member: " + memberId + " | date: " + date.format(FORMAT);
    }
}
