public class PostgreSQLConnection implements DatabaseConnection {
    @Override
    public void executeTestQuery() {
        System.out.println("Executing test query on PostgreSQL database...");
        System.out.println("SELECT 1;");
    }
}
