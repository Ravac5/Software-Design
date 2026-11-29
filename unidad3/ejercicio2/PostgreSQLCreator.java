public class PostgreSQLCreator extends DatabaseCreator {
    @Override
    public DatabaseConnection createConnection() {
        System.out.println("Creating PostgreSQL connection...");
        return new PostgreSQLConnection();
    }
}
