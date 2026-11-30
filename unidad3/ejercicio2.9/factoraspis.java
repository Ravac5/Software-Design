class factoraspis extends factorodiaSensor {
    public static final String nombreFactory = "SPI Factory";

    @Override
    public sensor crearSensor() {
        try {
            System.out.println("SPI Factory: Instantiating SPI sensor...");
            return new spisensor();
        } catch (Exception e) {
            System.out.println("SPI Factory: Exception during instantiation - " + e.getMessage());
            return null;
        }
    }
}