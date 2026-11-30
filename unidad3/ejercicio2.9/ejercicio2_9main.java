class ejercicio2_9main {
    public static void main(String[] args) {
        System.out.println("=== IoT Environmental Sensors Platform: Advanced Factory ===\n");

        // Cada factory crea un tipo de sensor específico y registra su estado inicial
        // Se pueden agregar nuevas factorías en tiempo de ejecución sin modificar este código

        factorodiaSensor modbusFactory = new factoramodbus();
        System.out.println();
        modbusFactory.registrarYCrear("address=1;baud=9600");

        System.out.println();
        factorodiaSensor i2cFactory = new factorai2c();
        System.out.println();
        i2cFactory.registrarYCrear("address=0x48;frequency=100kHz");

        System.out.println();
        factorodiaSensor spiFactory = new factoraspis();
        System.out.println();
        spiFactory.registrarYCrear("mode=0;clock=1MHz");
        System.out.println();

        System.out.println("=== End of IoT Sensor Initialization ===");
    }
}