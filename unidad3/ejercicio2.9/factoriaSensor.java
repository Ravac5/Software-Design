abstract class factorodiaSensor {
    String nombreFactory = "Sensor Factory";

    public abstract sensor crearSensor();

    public void registrarYCrear(String parametros) {
        sensor sensor = crearSensor();
        if (sensor == null) {
            System.out.println("[" + nombreFactory + "] Error: Could not create sensor instance.");
            return;
        }

        System.out.println("[" + nombreFactory + "] Creating sensor instance...");
        boolean inicializado = sensor.inicializar(parametros);

        if (!inicializado) {
            System.out.println("[" + nombreFactory + "] Exception during initialization - invalid parameters");
            return;
        }

        System.out.println("[" + nombreFactory + "] Sensor registered successfully.");
        System.out.println("[" + nombreFactory + "] Initial state: " + sensor.getEstado());
        System.out.println("[" + nombreFactory + "] Initial metrics: " + sensor.getMetricas());
    }
}