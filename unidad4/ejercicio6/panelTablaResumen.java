public class panelTablaResumen implements observadorCotizacion {
    @Override
    public void actualizar(cotizacion cotizacion) {
        System.out.printf("Tabla resumen: | %s | %.2f | anterior %.2f | %+.2f%% |%n",
                cotizacion.getSimbolo(), cotizacion.getPrecio(),
                cotizacion.getPrecioAnterior(), cotizacion.getVariacionPorcentual());
    }
}
