public interface almacenamiento {
    void guardar(String archivo, String contenido);
    String recuperar(String archivo);
}