public class ejercicio6main {
    public static void main(String[] args) {
        System.out.println("=== Panel de Cotizaciones Bursátiles en Tiempo Real ===\n");

        activoFinanciero accion = new activoFinanciero("ACME", 100.00);

        panelGraficoLineas grafico = new panelGraficoLineas();
        panelTablaResumen tabla = new panelTablaResumen();
        panelAlertasVolatilidad alertas = new panelAlertasVolatilidad(2.0);

        accion.suscribir(grafico);
        accion.suscribir(tabla);
        accion.suscribir(alertas);

        accion.actualizarPrecio(102.50);
        accion.actualizarPrecio(101.00);
        accion.actualizarPrecio(99.00);
        accion.actualizarPrecio(95.00);

        System.out.println("\n--- Se desuscribe el panel de tabla resumen ---");
        accion.desuscribir(tabla);
        accion.actualizarPrecio(97.00);

        System.out.println("\n--- Intento de precio inválido ---");
        accion.actualizarPrecio(-5.00);

        System.out.printf("%nPrecio final de %s: %.2f%n", accion.getSimbolo(), accion.getPrecioActual());
        System.out.println("\n=== Fin de la demostración ===");
    }
}
