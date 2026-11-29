public class ejercicio2_1main {
    public static void main(String[] args) {
        loanModule loans = new loanModule();
        queryModule queries = new queryModule();

        System.out.println("================ INITIAL CONFIGURATION ================");
        loans.showConfig();
        queries.showConfig();

        System.out.println();
        System.out.println("Same instance in both modules: " + (loans.getConfig() == queries.getConfig()));
        System.out.println("Same instance as getInstance(): " + (loans.getConfig() == libraryConfig.getInstance()));

        libraryConfig config = libraryConfig.getInstance();
        config.setLibraryName("Biblioteca Municipal");
        config.setMaxBooksPerMember(5);
        config.setLoanPeriodDays(21);

        System.out.println();
        System.out.println("================ UPDATED CONFIGURATION ================");
        loans.showConfig();
        queries.showConfig();

        System.out.println();
        System.out.println("================ VALIDATION TESTS =====================");
        try {
            config.setLibraryName("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Empty name rejected: " + e.getMessage());
        }
        try {
            config.setMaxBooksPerMember(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid max books rejected: " + e.getMessage());
        }
        try {
            config.setLoanPeriodDays(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid loan period rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Configuration after rejected values:");
        loans.showConfig();
        queries.showConfig();
        System.out.println("=======================================================");
    }
}
