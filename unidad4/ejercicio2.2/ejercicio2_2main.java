public class ejercicio2_2main {
    public static void main(String[] args) {
        System.out.println("=== Indicador de Estado de Conexión de Red ===\n");

        monitorRed monitor = new monitorRed();

        iconoBarraHerramientas icono = new iconoBarraHerramientas();
        textoBarraEstado texto = new textoBarraEstado();

        monitor.suscribir(icono);
        monitor.suscribir(texto);

        monitor.cambiarEstado(estadoRed.CONECTADO);
        monitor.cambiarEstado(estadoRed.INTERMITENTE);
        monitor.cambiarEstado(estadoRed.DESCONECTADO);

        System.out.println("\n--- Se desuscribe el texto de estado ---");
        monitor.desuscribir(texto);
        monitor.cambiarEstado(estadoRed.CONECTADO);

        System.out.println("\n--- Intento de repetir el mismo estado ---");
        monitor.cambiarEstado(estadoRed.CONECTADO);

        System.out.println("\n=== Fin de la demostración ===");
    }
}
