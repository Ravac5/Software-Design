public class ejercicio2_5main {
    public static void main(String[] args) {
        System.out.println("=== Generador de Enemigos para Videojuego de Acción ===\n");

        // Cliente: solicita la creación de enemigos indicando el tipo deseado
        // a la estructura creadora, sin conocer las clases concretas.

        fabricaEnemigos factorySoldado = new fabricaSoldadoRaso();
        enemigo e1 = factorySoldado.crearEnemigo();
        System.out.println("Enemigo creado: " + e1.getTipo());
        System.out.println("Salud: " + e1.getSalud());
        System.out.println("Daño: " + e1.getDaño());
        System.out.println("Velocidad: " + e1.getVelocidad());
        System.out.println();

        fabricaEnemigos factoryDrone = new fabricaDroneCombate();
        enemigo e2 = factoryDrone.crearEnemigo();
        System.out.println("Enemigo creado: " + e2.getTipo());
        System.out.println("Salud: " + e2.getSalud());
        System.out.println("Daño: " + e2.getDaño());
        System.out.println("Velocidad: " + e2.getVelocidad());
        System.out.println();

        // Verificación
        System.out.println("Tipos de enemigos distintos: " + !e1.getTipo().equals(e2.getTipo()));
        System.out.println("================================================");
    }
}