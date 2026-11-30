public class factoriaMqttFactory extends factoriaConectorIoT {
    public factoriaMqttFactory() {
        super("MQTT Factory");
    }

    @Override
    public conectorIoT crearConector() {
        try {
            System.out.println("MQTT Factory: Instantiating MQTT connector...");
            return new mqttConector();
        } catch (Exception e) {
            System.out.println("MQTT Factory: Exception during instantiation - " + e.getMessage());
            return null;
        }
    }
}