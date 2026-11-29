public class tarFactory extends factoradeCompresion {
    @Override
    public compresor crearCompresor() {
        System.out.println("Factory: Seleccionando compresor TAR...");
        return new tarCompresor();
    }
}
