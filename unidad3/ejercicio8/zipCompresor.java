public class zipCompresor implements compresor {
    @Override
    public void comprimir(String archivo) {
        System.out.println("Comprimiendo archivo: " + archivo + " con formato ZIP");
        System.out.println("Archivo ZIP generado con algoritmo de compresión estándar.");
    }

    @Override
    public String getFormato() {
        return "ZIP";
    }
}
