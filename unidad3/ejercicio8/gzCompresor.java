public class gzCompresor implements compresor {
    @Override
    public void comprimir(String archivo) {
        System.out.println("Comprimiendo archivo: " + archivo + " con formato GZ");
        System.out.println("Archivo GZ generado con compresión Gravity para espacio optimizado.");
    }

    @Override
    public String getFormato() {
        return "GZ";
    }
}
