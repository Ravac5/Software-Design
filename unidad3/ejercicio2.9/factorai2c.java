class factorai2c extends factorodiaSensor {
    public static final String nombreFactory = "I2C Factory";

    @Override
    public sensor crearSensor() {
        try {
            System.out.println("I2C Factory: Instantiating I2C sensor...");
            return new i2csensor();
        } catch (Exception e) {
            System.out.println("I2C Factory: Exception during instantiation - " + e.getMessage());
            return null;
        }
    }
}