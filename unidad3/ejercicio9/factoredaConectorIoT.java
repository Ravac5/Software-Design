public abstract class factoredaConectorIoT {
    private String nombreFactory;

    public factoredaConectorIoT(String nombreFactory) {
        this.nombreFactory = nombreFactory;
    }

    public abstract conectorIoT crearConector();

    public void registrarYCrear(String host, int puerto, String credenciales) {
        conectorIoT conector = crearConector();
        if (conector == null) {
            System.out.println("[" + nombreFactory + "] Error: Could not create connector instance.");
            return;
        }

        System.out.println("[" + nombreFactory + "] Creating connector instance...");
        boolean inicializado = conector.inicializar(host, puerto, credenciales);

        if (!inicializado) {
            System.out.println("[" + nombreFactory + "] Exception during initialization - invalid parameters");
            return;
        }

        System.out.println("[" + nombreFactory + "] Connector registered successfully.");
        System.out.println("[" + nombreFactory + "] Initial state: " + conector.getEstado());
        System.out.println("[" + nombreFactory + "] Initial metrics: " + conector.getMetricas());
    }
}