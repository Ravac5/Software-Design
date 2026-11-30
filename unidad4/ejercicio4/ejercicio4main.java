public class ejercicio4main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Alertas de Stock Bajo para Comercio Electrónico ===\n");

        producto laptop = new producto("Laptop Pro 14", 10, 5);

        observadorStock compras = new departamentoCompras();
        observadorStock marketing = new sistemaMarketing();

        laptop.suscribir(compras);
        laptop.suscribir(marketing);

        System.out.println("\n--- Ventas simuladas ---");
        laptop.vender(2);
        laptop.vender(2);
        laptop.vender(1); // stock = 5, igual al minimo: no se notifica
        laptop.vender(3); // stock = 2, por debajo del minimo: se notifica

        System.out.println("\n--- Reabastecimiento ---");
        laptop.reabastecer(10);

        System.out.println("\n--- Nuevas ventas ---");
        laptop.vender(8); // stock = 4, se notifica

        System.out.println("\n--- Se desuscribe el sistema de marketing ---");
        laptop.desuscribir(marketing);
        laptop.vender(2); // stock = 2, solo recibe la alerta compras

        System.out.println("\n--- Intento de venta inválida ---");
        laptop.vender(100);

        System.out.println("\n--- Estado final ---");
        System.out.println("Producto: " + laptop.getNombre()
                + " | stock: " + laptop.getStock()
                + " | minimo: " + laptop.getStockMinimo());

        System.out.println("\n=== Fin de la demostración ===");
    }
}
