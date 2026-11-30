public class gzFactory extends factoriaCompresion {
    @Override
    public compresor crearCompresor() {
        System.out.println("Factory: Seleccionando compresor GZ...");
        return new gzCompresor();
    }
}
