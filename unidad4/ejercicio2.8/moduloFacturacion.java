public class moduloFacturacion implements observadorInventario {
    @Override
    public void actualizar(eventoInventario evento) {
        if ("EGRESO".equals(evento.getOperacion())) {
            int unidadesFacturadas = evento.getStockAnterior() - evento.getStockActual();
            System.out.println("Módulo de facturación: generando registro de facturación para "
                    + unidadesFacturadas + " unidad(es) de " + evento.getNombreProducto()
                    + " [" + evento.getCodigoProducto() + "].");
        } else {
            System.out.println("Módulo de facturación: ingreso registrado para "
                    + evento.getNombreProducto() + " [" + evento.getCodigoProducto()
                    + "], sin factura emitida.");
        }
    }
}
