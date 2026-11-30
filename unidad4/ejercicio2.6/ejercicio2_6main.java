public class ejercicio2_6main {
    public static void main(String[] args) {
        System.out.println("=== Panel Financiero de Variación de Divisas ===\n");

        plataformaCambio plataforma = new plataformaCambio();

        graficoTendencia grafico = new graficoTendencia();
        tablaConversion tabla = new tablaConversion(1000.00);
        alarmaLimite alarma = new alarmaLimite(2.0);

        System.out.println("--- Suscripción de paneles ---");
        plataforma.suscribir(grafico);
        plataforma.suscribir(tabla);
        plataforma.suscribir(alarma);

        System.out.println("\n--- Cotización inicial del dólar ---");
        plataforma.actualizarCotizacion("USD", 1050.00);

        System.out.println("\n--- Actualización del dólar (variación leve) ---");
        plataforma.actualizarCotizacion("USD", 1060.50);

        System.out.println("\n--- Actualización del dólar (variación supera umbral) ---");
        plataforma.actualizarCotizacion("USD", 1105.00);

        System.out.println("\n--- Cotización inicial del euro ---");
        plataforma.actualizarCotizacion("EUR", 1150.00);

        System.out.println("\n--- Actualización del euro (baja) ---");
        plataforma.actualizarCotizacion("EUR", 1110.00);

        System.out.println("\n--- Se desuscribe la tabla de conversión ---");
        plataforma.desuscribir(tabla);
        plataforma.actualizarCotizacion("USD", 1098.00);

        System.out.println("\n--- Intento de cotización inválida ---");
        plataforma.actualizarCotizacion("USD", -50.00);

        System.out.println("\n=== Fin de la demostración ===");
    }
}
