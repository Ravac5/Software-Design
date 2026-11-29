public class ejercicio2_3main {
    public static void main(String[] args) {
        staffScreen staff = new staffScreen();
        queryScreen queries = new queryScreen();

        System.out.println("Same catalog in both screens: " + (staff.getCatalog() == queries.getCatalog()));
        System.out.println("Same catalog as getInstance(): " + (staff.getCatalog() == bookCatalog.getInstance()));

        System.out.println();
        System.out.println("================ STAFF SCREEN: ADD BOOKS ================");
        staff.addBook("LIB-001", "Cien anos de soledad", "Gabriel Garcia Marquez", 3);
        staff.addBook("LIB-002", "Rayuela", "Julio Cortazar", 2);
        staff.addBook("LIB-003", "El amor en los tiempos del colera", "Gabriel Garcia Marquez", 4);
        System.out.println("3 books added from the staff screen.");

        System.out.println();
        System.out.println("=========== QUERY SCREEN: CATALOG WITHOUT RELOADING ===========");
        queries.showCatalog();

        System.out.println();
        System.out.println("================ QUERY SCREEN: SEARCH BY TITLE ================");
        queries.showSearchResults("rayuela");

        System.out.println();
        System.out.println("================ QUERY SCREEN: SEARCH BY AUTHOR ===============");
        queries.showSearchResults("garcia marquez");

        System.out.println();
        System.out.println("================ STAFF SCREEN: UPDATE COPIES ================");
        book updated = staff.updateCopies("LIB-002", 5);
        System.out.println("Updated: " + updated);

        System.out.println();
        System.out.println("=========== QUERY SCREEN: CATALOG AFTER UPDATE ===========");
        queries.showCatalog();

        System.out.println();
        System.out.println("================ VALIDATION TESTS ================");
        try {
            staff.addBook("LIB-001", "Otro titulo", "Otro autor", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Duplicate code rejected: " + e.getMessage());
        }
        try {
            staff.addBook("LIB-004", "   ", "Autor de prueba", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Empty title rejected: " + e.getMessage());
        }
        try {
            staff.addBook("LIB-005", "Titulo de prueba", "Autor de prueba", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Negative copies rejected: " + e.getMessage());
        }
        try {
            staff.updateCopies("LIB-002", -3);
        } catch (IllegalArgumentException e) {
            System.out.println("Negative update rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("================ FINAL TOTAL ================");
        System.out.println("Total books in catalog: " + bookCatalog.getInstance().getTotalBooks());
        System.out.println("=============================================");
    }
}
