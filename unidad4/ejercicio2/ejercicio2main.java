public class ejercicio2main {
    public static void main(String[] args) {
        System.out.println("=== Sincronizador de Interfaz para Reproductor Multimedia ===\n");

        reproductorMultimedia reproductor = new reproductorMultimedia();

        barraControl barra = new barraControl();
        ventanaMiniatura miniatura = new ventanaMiniatura();
        widgetPantallaPrincipal widget = new widgetPantallaPrincipal();

        // Las vistas se suscriben al reproductor para reaccionar a sus cambios
        reproductor.registrarObservador(barra);
        reproductor.registrarObservador(miniatura);
        reproductor.registrarObservador(widget);

        reproductor.reproducir("Bohemian Rhapsody");
        reproductor.pausar();
        reproductor.cambiarCancion("Imagine");
        reproductor.detener();

        // Una vista se cierra y deja de recibir notificaciones
        System.out.println("\n--- Se cierra la ventana flotante de miniatura ---");
        reproductor.eliminarObservador(miniatura);

        reproductor.reproducir("Hotel California");

        System.out.println("\n=== Fin de la demostración ===");
    }
}
