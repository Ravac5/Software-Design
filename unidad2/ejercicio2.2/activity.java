import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public final class activity {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final LocalDateTime timestamp;
    private final String sector;
    private final String description;

    public activity(LocalDateTime timestamp, String sector, String description) {
        if (timestamp == null) {
            throw new IllegalArgumentException("timestamp must not be null");
        }
        if (sector == null || sector.trim().isEmpty()) {
            throw new IllegalArgumentException("sector must not be empty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("description must not be empty");
        }
        this.timestamp = timestamp;
        this.sector = sector.trim();
        this.description = description.trim();
    }

    public LocalDate getDate() {
        return timestamp.toLocalDate();
    }

    public LocalTime getTime() {
        return timestamp.toLocalTime();
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getSector() {
        return sector;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return timestamp.format(FORMAT) + " | " + sector + " | " + description;
    }
}
