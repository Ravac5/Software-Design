import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class activityLog {
    private static volatile activityLog instance;

    private final List<activity> activities = new ArrayList<>();
    private final Object lock = new Object();

    private activityLog() {
    }

    public static activityLog getInstance() {
        if (instance != null) {
            return instance;
        }
        synchronized (activityLog.class) {
            if (instance == null) {
                instance = new activityLog();
            }
            return instance;
        }
    }

    public void register(String sector, String description) {
        validate(sector, "sector");
        validate(description, "description");

        synchronized (lock) {
            activities.add(new activity(LocalDateTime.now(), sector.trim(), description.trim()));
        }
    }

    public List<activity> getHistory() {
        synchronized (lock) {
            return Collections.unmodifiableList(new ArrayList<>(activities));
        }
    }

    public List<activity> getBySector(String sector) {
        validate(sector, "sector");
        String normalizedSector = sector.trim();

        List<activity> filtered = new ArrayList<>();
        synchronized (lock) {
            for (activity event : activities) {
                if (event.getSector().equalsIgnoreCase(normalizedSector)) {
                    filtered.add(event);
                }
            }
        }
        return Collections.unmodifiableList(filtered);
    }

    public int getTotalEvents() {
        synchronized (lock) {
            return activities.size();
        }
    }

    private static void validate(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " must not be null or empty");
        }
    }
}
