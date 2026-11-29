import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public final class appointmentSlot {
    private final String professional;
    private final LocalDate date;
    private final LocalTime time;

    public appointmentSlot(String professional, LocalDate date, LocalTime time) {
        if (professional == null || professional.trim().isEmpty()) {
            throw new IllegalArgumentException("professional must not be empty");
        }
        if (date == null) {
            throw new IllegalArgumentException("date must not be null");
        }
        if (time == null) {
            throw new IllegalArgumentException("time must not be null");
        }
        this.professional = professional.trim();
        this.date = date;
        this.time = time;
    }

    public String getProfessional() {
        return professional;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof appointmentSlot)) {
            return false;
        }
        appointmentSlot slot = (appointmentSlot) other;
        return professional.equals(slot.professional)
                && date.equals(slot.date)
                && time.equals(slot.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(professional, date, time);
    }

    @Override
    public String toString() {
        return professional + " | " + date + " | " + time;
    }
}
