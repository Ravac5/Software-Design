public class eventoInventario {
    private final String codigoProducto;
    private final String nombreProducto;
    private final int stockAnterior;
    private final int stockActual;
    private final String operacion;

    public eventoInventario(String codigoProducto, String nombreProducto, int stockAnterior, int stockActual,
            String operacion) {
        this.codigoProducto = codigoProducto;
        this.nombreProducto = nombreProducto;
        this.stockAnterior = stockAnterior;
        this.stockActual = stockActual;
        this.operacion = operacion;
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getStockAnterior() {
        return stockAnterior;
    }

    public int getStockActual() {
        return stockActual;
    }

    public String getOperacion() {
        return operacion;
    }
}
