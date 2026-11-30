public class ejercicio2_5main {
    public static void main(String[] args) {
        System.out.println("=== Automatización de Persianas según Sensor de Luz Solar ===\n");

        sensorFotoelectrico sensorTerraza = new sensorFotoelectrico("Terraza", 30);
        sensorFotoelectrico sensorJardin = new sensorFotoelectrico("Jardín", 30);

        persianaMotorizada persianaLiving = new persianaMotorizada("Living");
        luzInterior luzLiving = new luzInterior("Living");
        persianaMotorizada persianaDormitorio = new persianaMotorizada("Dormitorio");

        System.out.println("--- Suscripciones ---");
        sensorTerraza.suscribir(persianaLiving);
        sensorTerraza.suscribir(luzLiving);
        sensorJardin.suscribir(persianaDormitorio);

        System.out.println("\n--- Aumento de luminosidad en terraza (activa respuestas simultáneas) ---");
        sensorTerraza.actualizarLuminosidad(75);

        System.out.println("\n--- Luminosidad media en terraza ---");
        sensorTerraza.actualizarLuminosidad(50);

        System.out.println("\n--- Baja luminosidad en terraza ---");
        sensorTerraza.actualizarLuminosidad(20);

        System.out.println("\n--- Cambio en sensor de jardín (sujeto observable independiente) ---");
        sensorJardin.actualizarLuminosidad(85);

        System.out.println("\n--- Se desuscribe la luz interior del sensor de terraza ---");
        sensorTerraza.desuscribir(luzLiving);
        sensorTerraza.actualizarLuminosidad(90);

        System.out.println("\n--- Intento de nivel inválido ---");
        sensorTerraza.actualizarLuminosidad(120);

        System.out.println("\n=== Fin de la demostración ===");
    }
}
