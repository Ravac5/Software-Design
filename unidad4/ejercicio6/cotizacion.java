public final class cotizacion {
    private final String simbolo;
    private final double precio;
    private final double precioAnterior;
    private final double variacionPorcentual;

    public cotizacion(String simbolo, double precio, double precioAnterior, double variacionPorcentual) {
        this.simbolo = simbolo;
        this.precio = precio;
        this.precioAnterior = precioAnterior;
        this.variacionPorcentual = variacionPorcentual;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public double getPrecio() {
        return precio;
    }

    public double getPrecioAnterior() {
        return precioAnterior;
    }

    public double getVariacionPorcentual() {
        return variacionPorcentual;
    }
}
