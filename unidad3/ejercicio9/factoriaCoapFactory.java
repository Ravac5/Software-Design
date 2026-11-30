public class factoriaCoapFactory extends factoriaConectorIoT {
    public factoriaCoapFactory() {
        super("CoAP Factory");
    }

    @Override
    public conectorIoT crearConector() {
        try {
            System.out.println("CoAP Factory: Instantiating CoAP connector...");
            return new coapConector();
        } catch (Exception e) {
            System.out.println("CoAP Factory: Exception during instantiation - " + e.getMessage());
            return null;
        }
    }
}