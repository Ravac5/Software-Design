public class gzFactory extends factoradeCompresion {
    @Override
    public compresor crearCompresor() {
        System.out.println("Factory: Seleccionando compresor GZ...");
        return new gzCompresor();
    }
}
