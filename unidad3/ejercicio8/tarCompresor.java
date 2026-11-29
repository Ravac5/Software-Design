public class tarCompresor implements compresor {
    @Override
    public void comprimir(String archivo) {
        System.out.println("Comprimiendo archivo: " + archivo + " con formato TAR");
        System.out.println("Archivo TAR generado con preservación de estructura de directorios.");
    }

    @Override
    public String getFormato() {
        return "TAR";
    }
}
