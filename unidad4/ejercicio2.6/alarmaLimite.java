public class alarmaLimite implements observadorCotizacion {
    private final double umbralPorcentaje;

    public alarmaLimite(double umbralPorcentaje) {
        this.umbralPorcentaje = Math.abs(umbralPorcentaje);
    }

    @Override
    public void actualizar(cotizacion cotizacionActualizada) {
        double diferencia = Math.abs(cotizacionActualizada.getDiferenciaPorcentual());
        if (diferencia >= umbralPorcentaje) {
            System.out.println("Alarma de límite: ALERTA - " + cotizacionActualizada.getDivisa()
                    + " varió " + String.format("%+.2f", cotizacionActualizada.getDiferenciaPorcentual())
                    + "% (umbral: " + String.format("%.2f", umbralPorcentaje) + "%).");
        } else {
            System.out.println("Alarma de límite: " + cotizacionActualizada.getDivisa()
                    + " dentro del umbral (" + String.format("%+.2f", cotizacionActualizada.getDiferenciaPorcentual())
                    + "%, umbral: " + String.format("%.2f", umbralPorcentaje) + "%).");
        }
    }
}
