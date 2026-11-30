public class panelGraficoLineas implements observadorCotizacion {
    @Override
    public void actualizar(cotizacion cotizacion) {
        String tendencia = cotizacion.getVariacionPorcentual() >= 0 ? "▲" : "▼";
        System.out.printf("Gráfico de líneas: %s %s %.2f (%+.2f%%)%n",
                cotizacion.getSimbolo(), tendencia,
                cotizacion.getPrecio(), cotizacion.getVariacionPorcentual());
    }
}
