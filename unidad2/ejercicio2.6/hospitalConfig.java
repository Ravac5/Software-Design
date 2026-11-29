import java.time.LocalTime;
import java.util.concurrent.atomic.AtomicInteger;

public final class hospitalConfig {
    private static final AtomicInteger CREATIONS = new AtomicInteger();

    private static final class Holder {
        private static final hospitalConfig INSTANCE = new hospitalConfig();
    }

    private volatile String hospitalName;
    private volatile LocalTime openingTime;
    private volatile LocalTime closingTime;
    private volatile int appointmentDurationMinutes;

    private hospitalConfig() {
        CREATIONS.incrementAndGet();
        hospitalName = "Hospital Central";
        openingTime = LocalTime.of(8, 0);
        closingTime = LocalTime.of(17, 0);
        appointmentDurationMinutes = 30;
    }

    public static hospitalConfig getInstance() {
        return Holder.INSTANCE;
    }

    public static int getCreationCount() {
        return CREATIONS.get();
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }

    public int getAppointmentDurationMinutes() {
        return appointmentDurationMinutes;
    }

    public synchronized void setHospitalName(String hospitalName) {
        if (hospitalName == null || hospitalName.trim().isEmpty()) {
            throw new IllegalArgumentException("hospital name must not be empty");
        }
        this.hospitalName = hospitalName.trim();
    }

    public synchronized void setOpeningTime(LocalTime openingTime) {
        if (openingTime == null) {
            throw new IllegalArgumentException("opening time must not be null");
        }
        if (!openingTime.isBefore(closingTime)) {
            throw new IllegalArgumentException("opening time must be before closing time");
        }
        this.openingTime = openingTime;
    }

    public synchronized void setClosingTime(LocalTime closingTime) {
        if (closingTime == null) {
            throw new IllegalArgumentException("closing time must not be null");
        }
        if (!closingTime.isAfter(openingTime)) {
            throw new IllegalArgumentException("closing time must be after opening time");
        }
        this.closingTime = closingTime;
    }

    public synchronized void setSchedule(LocalTime openingTime, LocalTime closingTime) {
        if (openingTime == null || closingTime == null) {
            throw new IllegalArgumentException("opening and closing times must not be null");
        }
        if (!closingTime.isAfter(openingTime)) {
            throw new IllegalArgumentException("closing time must be after opening time");
        }
        this.openingTime = openingTime;
        this.closingTime = closingTime;
    }

    public synchronized void setAppointmentDurationMinutes(int appointmentDurationMinutes) {
        if (appointmentDurationMinutes <= 0) {
            throw new IllegalArgumentException("appointment duration must be greater than zero");
        }
        this.appointmentDurationMinutes = appointmentDurationMinutes;
    }
}
