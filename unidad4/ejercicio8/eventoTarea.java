public final class eventoTarea {
    private final String idTarea;
    private final String titulo;
    private final estadoTarea estadoAnterior;
    private final estadoTarea estadoNuevo;

    public eventoTarea(String idTarea, String titulo, estadoTarea estadoAnterior, estadoTarea estadoNuevo) {
        this.idTarea = idTarea;
        this.titulo = titulo;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
    }

    public String getIdTarea() {
        return idTarea;
    }

    public String getTitulo() {
        return titulo;
    }

    public estadoTarea getEstadoAnterior() {
        return estadoAnterior;
    }

    public estadoTarea getEstadoNuevo() {
        return estadoNuevo;
    }
}
