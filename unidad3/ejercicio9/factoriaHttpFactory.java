public class factoriaHttpFactory extends factoriaConectorIoT {
    public factoriaHttpFactory() {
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