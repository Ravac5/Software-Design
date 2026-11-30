public class ejercicio9main {
    public static void main(String[] args) {
        System.out.println("=== IoT Telemetry Platform: Advanced Connector Factory ===\n");

        // Factory patterns: each factory creates a specific IoT connector type
        // and registers its initial state and metrics

        factoriaConectorIoT mqttFactory = new factoriaMqttFactory();
        System.out.println();
        mqttFactory.registrarYCrear("broker.hivemq.com", 1883, "client123");
        System.out.println();

        factoriaConectorIoT httpFactory = new factoriaHttpFactory();
        System.out.println();
        httpFactory.registrarYCrear("api.servicios.ioT", 80, "token_seguro_456");
        System.out.println();

        factoriaConectorIoT coapFactory = new factoriaCoapFactory();
        System.out.println();
        coapFactory.registrarYCrear("sensores.local", 5683, "sin_credenciales");
        System.out.println();

        System.out.println("=== End of IoT Connector Initialization ===");
    }
}