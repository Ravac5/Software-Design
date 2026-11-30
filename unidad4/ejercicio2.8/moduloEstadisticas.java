public class moduloEstadisticas implements observadorInventario {
    private int totalMovimientos;
    private int unidadesIngresadas;
    private int unidadesEgresadas;

    @Override
    public void actualizar(eventoInventario evento) {
        totalMovimientos++;
        int diferencia = evento.getStockActual() - evento.getStockAnterior();
        if (diferencia > 0) {
            unidadesIngresadas += diferencia;
        } else {
            unidadesEgresadas += Math.abs(diferencia);
        }

        System.out.println("Módulo de estadísticas: movimiento #" + totalMovimientos
                + " en " + evento.getNombreProducto()
                + " | ingresadas: " + unidadesIngresadas
                + " | egresadas: " + unidadesEgresadas
                + " | stock actual: " + evento.getStockActual() + ".");
    }
}
