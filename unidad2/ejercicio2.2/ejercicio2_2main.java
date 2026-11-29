public class ejercicio2_2main {
    public static void main(String[] args) {
        loanSector loans = new loanSector();
        returnSector returns = new returnSector();
        memberServiceSector members = new memberServiceSector();

        System.out.println("Same log in all sectors: "
                + (loans.getLog() == returns.getLog()
                && returns.getLog() == members.getLog()));
        System.out.println("Same log as getInstance(): "
                + (loans.getLog() == activityLog.getInstance()));

        loans.registerActivity("Socio 101 retiro 'Cien anos de soledad'");
        returns.registerActivity("Socio 101 devolvio 'Cien anos de soledad'");
        members.registerActivity("Socio 205 actualizo sus datos");
        loans.registerActivity("Socio 310 retiro 'Rayuela'");
        returns.registerActivity("Socio 310 devolvio 'Rayuela'");
        members.registerActivity("Socio 412 consulto disponibilidad");

        activityLog log = activityLog.getInstance();

        System.out.println();
        System.out.println("Total events: " + log.getTotalEvents());

        System.out.println();
        System.out.println("================ FULL HISTORY ================");
        for (activity event : log.getHistory()) {
            System.out.println(event);
        }

        System.out.println();
        System.out.println("================ FILTER: " + loanSector.SECTOR + " ================");
        for (activity event : log.getBySector(loanSector.SECTOR)) {
            System.out.println(event);
        }

        System.out.println();
        System.out.println("================ VALIDATION TESTS ================");
        try {
            log.register("", "Invalid event");
        } catch (IllegalArgumentException e) {
            System.out.println("Empty sector rejected: " + e.getMessage());
        }
        try {
            log.register(loanSector.SECTOR, "   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Empty description rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("================ IMMUTABLE QUERY ================");
        try {
            log.getHistory().clear();
            System.out.println("History was modified (unexpected)");
        } catch (UnsupportedOperationException e) {
            System.out.println("History cannot be modified from queries");
        }
        System.out.println("Total events after failed modification: " + log.getTotalEvents());
        System.out.println("=================================================");
    }
}
