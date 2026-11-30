public class ejercicio5main {
    public static void main(String[] args) {
        System.out.println("=== Monitor de Sensores de Humo en Edificio Inteligente ===\n");

        sensorHumo sensorPlanta1 = new sensorHumo("S-01", "Planta 1 - Recepción", 40);
        sensorHumo sensorPlanta2 = new sensorHumo("S-02", "Planta 2 - Oficinas", 40);
        sensorHumo sensorPlanta3 = new sensorHumo("S-03", "Planta 3 - Almacén", 50);

        centralAlarmas central = new centralAlarmas();
        sistemaRociadores rociadores = new sistemaRociadores();
        servicioConserjeria conserjeria = new servicioConserjeria();

        // La central y conserjería escuchan las tres fuentes de peligro
        System.out.println("Suscripciones iniciales:");
        sensorPlanta1.suscribir(central);
        sensorPlanta2.suscribir(central);
        sensorPlanta3.suscribir(central);
        sensorPlanta1.suscribir(conserjeria);
        sensorPlanta2.suscribir(conserjeria);
        sensorPlanta3.suscribir(conserjeria);

        // Los rociadores solo cubren las zonas de mayor riesgo
        sensorPlanta1.suscribir(rociadores);
        sensorPlanta3.suscribir(rociadores);

        System.out.println("\n--- Detección en Planta 2 ---");
        sensorPlanta2.detectarHumo(55);

        System.out.println("\n--- Detección en Planta 3 ---");
        sensorPlanta3.detectarHumo(60);

        // Se agrega un nuevo tipo de dispositivo sin modificar los sensores
        System.out.println("\n--- Se agrega el sistema de evacuación ---");
        sistemaEvacuacion evacuacion = new sistemaEvacuacion();
        sensorPlanta1.suscribir(evacuacion);
        sensorPlanta2.suscribir(evacuacion);
        sensorPlanta3.suscribir(evacuacion);

        System.out.println("\n--- Detección en Planta 1 ---");
        sensorPlanta1.detectarHumo(45);

        System.out.println("\n--- Detección por debajo del umbral en Planta 1 ---");
        sensorPlanta1.detectarHumo(20);

        System.out.println("\n=== Fin de la demostración ===");
    }
}
