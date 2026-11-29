public class memberServiceSector {
    public static final String SECTOR = "Atencion a socios";

    private final activityLog log;

    public memberServiceSector() {
        log = activityLog.getInstance();
    }

    public activityLog getLog() {
        return log;
    }

    public void registerActivity(String description) {
        log.register(SECTOR, description);
    }
}
