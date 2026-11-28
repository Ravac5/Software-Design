public class document{

    private String nombreArchivo;
    private String autor;

    public document(String nombreArchivo, String autor){
        this.nombreArchivo = nombreArchivo;
        this.autor = autor;
    }

    public String getNombreArchivo(){
        return nombreArchivo;
    }

    public String getAutor(){
        return autor;
    }
}
