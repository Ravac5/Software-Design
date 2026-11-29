public class loanSector {
    public static final String SECTOR = "Prestamos";

    private final activityLog log;

    public loanSector() {
        log = activityLog.getInstance();
    }

    public activityLog getLog() {
        return log;
    }

    public void registerActivity(String description) {
        log.register(SECTOR, description);
    }
}
