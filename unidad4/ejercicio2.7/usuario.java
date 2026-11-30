public class usuario implements observadorCanal {
    private final String nombre;

    public usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void recibir(video videoPublicado) {
        System.out.println("[Alerta emergente para " + nombre + "] Nuevo video en canal ["
                + videoPublicado.getCanalId() + "] de " + videoPublicado.getCreador()
                + ": \"" + videoPublicado.getTitulo() + "\" ("
                + videoPublicado.getDuracionMinutos() + " min).");
    }
}
