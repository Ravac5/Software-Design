public class factoraxml extends factoriaImportadora {
    @Override
    public importadora crearImportadora() {
        System.out.println("Factory: Seleccionando importador XML...");
        return new xmlimportadora();
    }
}