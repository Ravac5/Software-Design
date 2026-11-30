public class notificacionPanelWeb implements observadorPrecio {
    private final String usuario;

    public notificacionPanelWeb(String usuario) {
        this.usuario = usuario;
    }

    @Override
    public void actualizar(String nombreProducto, double precioAnterior, double precioNuevo, double porcentajeRebaja) {
        String prioridad = porcentajeRebaja >= 30 ? "ALTA" : porcentajeRebaja >= 10 ? "MEDIA" : "BAJA";
        System.out.println("[Panel web - " + usuario + "] Notificación de prioridad " + prioridad
                + ": \"" + nombreProducto + "\" tiene una rebaja del "
                + String.format("%.2f", porcentajeRebaja) + "%. Precio actual: $"
                + String.format("%.2f", precioNuevo) + ".");
    }
}
