public class zipFactory extends factoriaCompresion {
    @Override
    public compresor crearCompresor() {
        System.out.println("Factory: Seleccionando compresor ZIP...");
        return new zipCompresor();
    }
}
