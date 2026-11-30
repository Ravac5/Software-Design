public class almacenamientoLocal implements almacenamiento {
    @Override
    public void guardar(String archivo, String contenido) {
        System.out.println("Almacenando archivo localmente: " + archivo);
        // Simulación de guardado en disco
        System.out.println("Contenido guardado en disco local.");
    }

    @Override
    public String recuperar(String archivo) {
        System.out.println("Recuperando archivo localmente: " + archivo);
        return "Contenido de " + archivo + " desde disco local";
    }
}