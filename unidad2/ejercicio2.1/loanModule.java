public class loanModule {
    private final libraryConfig config;

    public loanModule() {
        config = libraryConfig.getInstance();
    }

    public libraryConfig getConfig() {
        return config;
    }

    public void showConfig() {
        System.out.println("[LOANS] Library: " + config.getLibraryName());
        System.out.println("[LOANS] Max books per member: " + config.getMaxBooksPerMember());
        System.out.println("[LOANS] Loan period: " + config.getLoanPeriodDays() + " days");
    }
}
