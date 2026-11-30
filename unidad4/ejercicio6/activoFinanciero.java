public class activoFinanciero extends sujetoCotizacion {
    private final String simbolo;
    private double precioActual;

    public activoFinanciero(String simbolo, double precioInicial) {
        if (precioInicial <= 0) {
            throw new IllegalArgumentException("El precio inicial debe ser mayor que cero.");
        }
        this.simbolo = simbolo;
        this.precioActual = precioInicial;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public double getPrecioActual() {
        return precioActual;
    }

    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio <= 0) {
            System.out.println("Precio rechazado: debe ser mayor que cero.");
            return;
        }

        double precioAnterior = precioActual;
        double variacion = ((nuevoPrecio - precioAnterior) / precioAnterior) * 100.0;
        precioActual = nuevoPrecio;

        cotizacion actual = new cotizacion(simbolo, nuevoPrecio, precioAnterior, variacion);
        System.out.printf("%n%s: %.2f -> %.2f (%+.2f%%)%n",
                simbolo, precioAnterior, nuevoPrecio, variacion);

        notificarObservadores(actual);
    }
}
