public class tarFactory extends factoriaCompresion {
    @Override
    public compresor crearCompresor() {
        System.out.println("Factory: Seleccionando compresor TAR...");
        return new tarCompresor();
    }
}
