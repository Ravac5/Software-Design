public class lector implements observadorNoticias {
    private final String nombre;

    public lector(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void recibir(noticia noticia) {
        System.out.println("Bandeja de " + nombre + ": [" + noticia.getCategoria() + "] "
                + noticia.getTitulo() + " (por " + noticia.getAutor() + ")");
    }

    @Override
    public String toString() {
        return nombre;
    }
}
