public class factorEhttpFactory extends factoredaConectorIoT {
    public factorEhttpFactory() {
        super("HTTP Factory");
    }

    @Override
    public conectorIoT crearConector() {
        try {
            System.out.println("HTTP Factory: Instantiating HTTP connector...");
            return new httpConector();
        } catch (Exception e) {
            System.out.println("HTTP Factory: Exception during instantiation - " + e.getMessage());
            return null;
        }
    }
}