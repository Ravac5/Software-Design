public class creadorAlmacenamientoLocal extends creadorAlmacenamiento {
    @Override
    public almacenamiento crearAlmacenamiento() {
        System.out.println("Factory: Creando conector de almacenamiento local...");
        return new almacenamientoLocal();
    }
}