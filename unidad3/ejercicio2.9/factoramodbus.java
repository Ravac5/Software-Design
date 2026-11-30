class factoramodbus extends factorodiaSensor {
    public static final String nombreFactory = "ModBus Factory";

    @Override
    public sensor crearSensor() {
        try {
            System.out.println("ModBus Factory: Instantiating ModBus sensor...");
            return new modbussensor();
        } catch (Exception e) {
            System.out.println("ModBus Factory: Exception during instantiation - " + e.getMessage());
            return null;
        }
    }
}