public class factoraxml extends factoradeImportadora {
    @Override
    public importadora crearImportadora() {
        System.out.println("Factory: Seleccionando importador XML...");
        return new xmlimportadora();
    }
}