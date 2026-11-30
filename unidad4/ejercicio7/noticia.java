public final class noticia {
    private final String titulo;
    private final categoriaNoticia categoria;
    private final String autor;

    public noticia(String titulo, categoriaNoticia categoria, String autor) {
        this.titulo = titulo;
        this.categoria = categoria;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public categoriaNoticia getCategoria() {
        return categoria;
    }

    public String getAutor() {
        return autor;
    }
}
