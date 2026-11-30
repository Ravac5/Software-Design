public class graficoTendencia implements observadorCotizacion {
    @Override
    public void actualizar(cotizacion cotizacionActualizada) {
        String tendencia;
        double diferencia = cotizacionActualizada.getDiferenciaPorcentual();
        if (diferencia > 0) {
            tendencia = "ALCISTA ▲";
        } else if (diferencia < 0) {
            tendencia = "BAJISTA ▼";
        } else {
            tendencia = "ESTABLE ■";
        }

        System.out.println("Gráfico de tendencia: " + cotizacionActualizada.getDivisa()
                + " " + tendencia
                + " | actual: " + String.format("%.4f", cotizacionActualizada.getValorActual())
                + " | variación: " + String.format("%+.2f", diferencia) + "%");
    }
}
