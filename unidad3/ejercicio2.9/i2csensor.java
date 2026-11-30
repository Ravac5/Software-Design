public class i2csensor implements sensor {
    private String estado;
    private String metricas;

    @Override
    public boolean inicializar(String parametros) {
        System.out.println("I2C Sensor: Initializing with parameters=" + parametros);
        if (parametros == null || parametros.isEmpty()) {
            System.out.println("I2C Sensor: Error - Invalid parameters");
            return false;
        }
        // Simulación de validación de dirección I2C
        if (!parametros.contains("address=")) {
            System.out.println("I2C Sensor: Error - Missing I2C address");
            return false;
        }
        this.estado = "Configurado";
        this.metricas = "protocol:I2C;" + parametros;
        System.out.println("I2C Sensor: Initialization complete");
        return true;
    }

    @Override
    public String leerDatos() {
        return "I2C data read successfully";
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