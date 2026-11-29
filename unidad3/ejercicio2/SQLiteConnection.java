public class SQLiteConnection implements DatabaseConnection {
    @Override
    public void executeTestQuery() {
        System.out.println("Executing test query on SQLite database...");
        System.out.println("SELECT 1;");
    }
}
