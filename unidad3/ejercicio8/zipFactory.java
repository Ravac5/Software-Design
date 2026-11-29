public class zipFactory extends factoradeCompresion {
    @Override
    public compresor crearCompresor() {
        System.out.println("Factory: Seleccionando compresor ZIP...");
        return new zipCompresor();
    }
}
