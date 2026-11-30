public class notificacionEmail implements observadorPrecio {
    private final String correoDestino;

    public notificacionEmail(String correoDestino) {
        this.correoDestino = correoDestino;
    }

    @Override
    public void actualizar(String nombreProducto, double precioAnterior, double precioNuevo, double porcentajeRebaja) {
        String etiquetaOferta = porcentajeRebaja >= 20 ? "¡Gran oferta!" : "Oferta disponible";
        System.out.println("[Email a " + correoDestino + "] " + etiquetaOferta
                + " El producto \"" + nombreProducto + "\" bajó de $"
                + String.format("%.2f", precioAnterior) + " a $"
                + String.format("%.2f", precioNuevo)
                + " (-" + String.format("%.2f", porcentajeRebaja) + "%).");
    }
}
