public class queryModule {
    private final libraryConfig config;

    public queryModule() {
        config = libraryConfig.getInstance();
    }

    public libraryConfig getConfig() {
        return config;
    }

    public void showConfig() {
        System.out.println("[QUERIES] Library: " + config.getLibraryName());
        System.out.println("[QUERIES] Max books per member: " + config.getMaxBooksPerMember());
        System.out.println("[QUERIES] Loan period: " + config.getLoanPeriodDays() + " days");
    }
}
