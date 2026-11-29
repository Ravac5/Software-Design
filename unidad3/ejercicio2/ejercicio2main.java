public class ejercicio2main {
    public static void main(String[] args) {
        DatabaseCreator sqliteCreator = new SQLiteCreator();
        DatabaseConnection sqliteConnection = sqliteCreator.createConnection();
        sqliteConnection.executeTestQuery();

        System.out.println();

        DatabaseCreator postgreSQLCreator = new PostgreSQLCreator();
        DatabaseConnection postgreSQLConnection = postgreSQLCreator.createConnection();
        postgreSQLConnection.executeTestQuery();
    }
}
