public class SQLiteCreator extends DatabaseCreator {
    @Override
    public DatabaseConnection createConnection() {
        System.out.println("Creating SQLite connection...");
        return new SQLiteConnection();
    }
}
