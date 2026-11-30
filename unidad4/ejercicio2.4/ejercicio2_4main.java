public class ejercicio2_4main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Alertas de Precio en Lista de Deseos ===\n");

        producto auriculares = new producto("Auriculares Bluetooth", 150.00);
        producto teclado = new producto("Teclado Mecánico", 200.00);

        notificacionEmail emailAna = new notificacionEmail("ana@correo.com");
        notificacionPanelWeb panelAna = new notificacionPanelWeb("Ana");

        notificacionEmail emailLuis = new notificacionEmail("luis@correo.com");
        notificacionPanelWeb panelLuis = new notificacionPanelWeb("Luis");

        // Ana sigue ambos productos; Luis solo sigue el teclado.
        System.out.println("--- Suscripciones ---");
        auriculares.suscribir(emailAna);
        auriculares.suscribir(panelAna);

        teclado.suscribir(emailAna);
        teclado.suscribir(panelAna);
        teclado.suscribir(emailLuis);
        teclado.suscribir(panelLuis);

        System.out.println("\n--- Baja de precio en auriculares (notifica solo canales vinculados) ---");
        auriculares.actualizarPrecio(120.00);

        System.out.println("\n--- Aumento de precio en auriculares (no debe notificar) ---");
        auriculares.actualizarPrecio(135.00);

        System.out.println("\n--- Mismo precio en auriculares ---");
        auriculares.actualizarPrecio(135.00);

        System.out.println("\n--- Baja importante en teclado (notifica solo canales del teclado) ---");
        teclado.actualizarPrecio(140.00);

        System.out.println("\n--- Se desuscribe el panel web de Ana de los auriculares ---");
        auriculares.desuscribir(panelAna);
        auriculares.actualizarPrecio(99.99);

        System.out.println("\n--- Intento de precio inválido ---");
        auriculares.actualizarPrecio(-10.00);

        System.out.println("\nPrecios finales:");
        System.out.println("- " + auriculares.getNombre() + ": $"
                + String.format("%.2f", auriculares.getPrecioActual()));
        System.out.println("- " + teclado.getNombre() + ": $"
                + String.format("%.2f", teclado.getPrecioActual()));

        System.out.println("\n=== Fin de la demostración ===");
    }
}
