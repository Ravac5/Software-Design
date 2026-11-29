public class returnSector {
    public static final String SECTOR = "Devoluciones";

    private final activityLog log;

    public returnSector() {
        log = activityLog.getInstance();
    }

    public activityLog getLog() {
        return log;
    }

    public void registerActivity(String description) {
        log.register(SECTOR, description);
    }
}
