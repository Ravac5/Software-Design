public final class resultadoNotificacion {
    private final String entidad;
    private final boolean exitoso;
    private final String detalle;

    public resultadoNotificacion(String entidad, boolean exitoso, String detalle) {
        this.entidad = entidad;
        this.exitoso = exitoso;
        this.detalle = detalle;
    }

    public String getEntidad() {
        return entidad;
    }

    public boolean isExitoso() {
        return exitoso;
    }

    public String getDetalle() {
        return detalle;
    }
}
