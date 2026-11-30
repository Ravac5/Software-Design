public class tablaConversion implements observadorCotizacion {
    private final double montoBase;

    public tablaConversion(double montoBase) {
        this.montoBase = montoBase;
    }

    @Override
    public void actualizar(cotizacion cotizacionActualizada) {
        double convertido = montoBase / cotizacionActualizada.getValorActual();
        System.out.println("Tabla de conversión: " + String.format("%.2f", montoBase)
                + " ARS = " + String.format("%.2f", convertido) + " "
                + cotizacionActualizada.getDivisa()
                + " (cotización: " + String.format("%.4f", cotizacionActualizada.getValorActual()) + ")");
    }
}
