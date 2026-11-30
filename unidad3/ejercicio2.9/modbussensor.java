public class modbussensor implements sensor {
    private String estado;
    private String metricas;

    @Override
    public boolean inicializar(String parametros) {
        System.out.println("ModBus Sensor: Initializing with parameters=" + parametros);
        if (parametros == null || parametros.isEmpty()) {
            System.out.println("ModBus Sensor: Error - Invalid parameters");
            return false;
        }
        // Simulación de validación de dirección ModBus
        if (!parametros.contains("address=")) {
            System.out.println("ModBus Sensor: Error - Missing ModBus address");
            return false;
        }
        this.estado = "Configurado";
        this.metricas = "protocol:ModBus;" + parametros;
        System.out.println("ModBus Sensor: Initialization complete");
        return true;
    }

    @Override
    public String leerDatos() {
        return "ModBus data read successfully";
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