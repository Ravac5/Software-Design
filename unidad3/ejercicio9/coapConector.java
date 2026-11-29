public class coapConector implements conectorIoT {
    private String estado;
    private String metricas;

    @Override
    public boolean inicializar(String host, int puerto, String credenciales) {
        System.out.println("CoAP Connector: Initializing with host=" + host + ", port=" + puerto);
        if (host == null || host.isEmpty()) {
            System.out.println("CoAP Connector: Error - Invalid host parameter");
            return false;
        }
        if (puerto <= 0 || puerto > 65535) {
            System.out.println("CoAP Connector: Error - Invalid port parameter");
            return false;
        }
        if (credenciales == null || credenciales.isEmpty()) {
            System.out.println("CoAP Connector: Error - Missing credentials");
            return false;
        }
        this.estado = "Configurado";
        this.metricas = "host:" + host + ":port:" + puerto;
        System.out.println("CoAP Connector: Initialization complete");
        return true;
    }

    @Override
    public boolean conectar() {
        System.out.println("CoAP Connector: Connecting (Observe request)...");
        this.estado = "Conectado";
        System.out.println("CoAP Connector: Connection established");
        return true;
    }

    @Override
    public boolean desconectar() {
        System.out.println("CoAP Connector: Disconnecting...");
        this.estado = "Desconectado";
        System.out.println("CoAP Connector: Connection terminated");
        return true;
    }

    @Override
    public String getEstado() {
        return this.estado;
    }

    @Override
    public String getMetricas() {
        return this.metricas;
    }
}