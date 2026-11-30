public class panelAlertasVolatilidad implements observadorCotizacion {
    private final double umbralPorcentual;

    public panelAlertasVolatilidad(double umbralPorcentual) {
        this.umbralPorcentual = umbralPorcentual;
    }

    @Override
    public void actualizar(cotizacion cotizacion) {
        if (Math.abs(cotizacion.getVariacionPorcentual()) >= umbralPorcentual) {
            System.out.printf("ALERTA DE VOLATILIDAD: %s varió %+.2f%% (umbral %.2f%%)%n",
                    cotizacion.getSimbolo(), cotizacion.getVariacionPorcentual(), umbralPorcentual);
        }
    }
}
