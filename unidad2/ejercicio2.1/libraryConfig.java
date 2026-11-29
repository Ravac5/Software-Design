public final class libraryConfig {
    private static volatile libraryConfig instance;

    private volatile String libraryName;
    private volatile int maxBooksPerMember;
    private volatile int loanPeriodDays;

    private libraryConfig() {
        libraryName = "Biblioteca Central";
        maxBooksPerMember = 3;
        loanPeriodDays = 14;
    }

    public static libraryConfig getInstance() {
        if (instance != null) {
            return instance;
        }
        synchronized (libraryConfig.class) {
            if (instance == null) {
                instance = new libraryConfig();
            }
            return instance;
        }
    }

    public String getLibraryName() {
        return libraryName;
    }

    public int getMaxBooksPerMember() {
        return maxBooksPerMember;
    }

    public int getLoanPeriodDays() {
        return loanPeriodDays;
    }

    public void setLibraryName(String libraryName) {
        if (libraryName == null || libraryName.trim().isEmpty()) {
            throw new IllegalArgumentException("library name must not be empty");
        }
        this.libraryName = libraryName.trim();
    }

    public void setMaxBooksPerMember(int maxBooksPerMember) {
        if (maxBooksPerMember <= 0) {
            throw new IllegalArgumentException("max books per member must be greater than zero");
        }
        this.maxBooksPerMember = maxBooksPerMember;
    }

    public void setLoanPeriodDays(int loanPeriodDays) {
        if (loanPeriodDays <= 0) {
            throw new IllegalArgumentException("loan period must be greater than zero");
        }
        this.loanPeriodDays = loanPeriodDays;
    }
}
