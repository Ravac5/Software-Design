public class ejercicio2_3main {
    public static void main(String[] args) {
        System.out.println("=== Marcador de Puntuación para Videojuego Sencillo ===\n");

        marcadorPuntuacion marcador = new marcadorPuntuacion();

        pantallaJuego pantalla = new pantallaJuego();
        sistemaRecords records = new sistemaRecords();

        marcador.suscribir(pantalla);
        marcador.suscribir(records);

        System.out.println("\n--- Acciones del jugador ---");
        marcador.sumarPuntos(100, "destruir un obstáculo");
        marcador.sumarPuntos(250, "recolectar una moneda especial");
        marcador.sumarPuntos(50, "destruir un obstáculo");

        System.out.println("\n--- Se desuscribe la pantalla de juego ---");
        marcador.desuscribir(pantalla);
        marcador.sumarPuntos(300, "completar un nivel");

        System.out.println("\n--- Se vuelve a suscribir la pantalla de juego ---");
        marcador.suscribir(pantalla);
        marcador.sumarPuntos(75, "recolectar un objeto");

        System.out.println("\n--- Intento de sumar puntos inválidos ---");
        marcador.sumarPuntos(-20, "acción inválida");

        System.out.println("\nPuntuación final: " + marcador.getPuntuacion());
        System.out.println("\n=== Fin de la demostración ===");
    }
}
