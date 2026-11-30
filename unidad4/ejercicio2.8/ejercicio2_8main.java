public class ejercicio2_8main {
    public static void main(String[] args) {
        System.out.println("=== Refactorización de Código Acoplado hacia Bus de Eventos ===\n");

        productoInventario producto = new productoInventario("P-100", "Notebook Pro", 10);

        moduloFacturacion facturacion = new moduloFacturacion();
        moduloEstadisticas estadisticas = new moduloEstadisticas();

        System.out.println("--- Suscripción de módulos independientes ---");
        producto.suscribir(facturacion);
        producto.suscribir(estadisticas);

        System.out.println("\n--- Ingreso de stock ---");
        producto.agregarStock(5);

        System.out.println("\n--- Retiro de stock (genera facturación) ---");
        producto.retirarStock(3);

        System.out.println("\n--- Otro retiro de stock ---");
        producto.retirarStock(2);

        System.out.println("\n--- Se desuscribe el módulo de facturación ---");
        producto.desuscribir(facturacion);
        producto.agregarStock(4);

        System.out.println("\n--- Intento de retiro inválido ---");
        producto.retirarStock(100);

        System.out.println("\nStock final de " + producto.getNombre() + ": " + producto.getStock());
        System.out.println("\n=== Fin de la demostración ===");
    }
}
