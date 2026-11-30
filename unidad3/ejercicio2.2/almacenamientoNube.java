public class almacenamientoNube implements almacenamiento {
    @Override
    public void guardar(String archivo, String contenido) {
        System.out.println("Subiendo archivo a la nube: " + archivo);
        // Simulación de subida a la nube
        System.out.println("Archivo subido exitosamente a la nube.");
    }

    @Override
    public String recuperar(String archivo) {
        System.out.println("Descargando archivo desde la nube: " + archivo);
        return "Contenido de " + archivo + " descargado desde la nube";
    }
}