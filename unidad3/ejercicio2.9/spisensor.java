public class spisensor implements sensor {
    private String estado;
    private String metricas;

    @Override
    public boolean inicializar(String parametros) {
        System.out.println("SPI Sensor: Initializing with parameters=" + parametros);
        if (parametros == null || parametros.isEmpty()) {
            System.out.println("SPI Sensor: Error - Invalid parameters");
            return false;
        }
        // Simulación de validación de modo SPI
        if (!parametros.contains("mode=")) {
            System.out.println("SPI Sensor: Error - Missing SPI mode");
            return false;
        }
        this.estado = "Configurado";
        this.metricas = "protocol:SPI;" + parametros;
        System.out.println("SPI Sensor: Initialization complete");
        return true;
    }

    @Override
    public String leerDatos() {
        return "SPI data read successfully";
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