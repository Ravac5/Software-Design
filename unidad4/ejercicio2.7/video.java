public class video {
    private final String canalId;
    private final String titulo;
    private final String creador;
    private final int duracionMinutos;

    public video(String canalId, String titulo, String creador, int duracionMinutos) {
        this.canalId = canalId;
        this.titulo = titulo;
        this.creador = creador;
        this.duracionMinutos = duracionMinutos;
    }

    public String getCanalId() {
        return canalId;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCreador() {
        return creador;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }
}
