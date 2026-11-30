public class creadorAlmacenamientoNube extends creadorAlmacenamiento {
    @Override
    public almacenamiento crearAlmacenamiento() {
        System.out.println("Factory: Creando conector de almacenamiento en la nube...");
        return new almacenamientoNube();
    }
}