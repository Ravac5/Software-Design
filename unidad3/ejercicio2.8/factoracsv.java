public class factoracsv extends factoradeImportadora {
    @Override
    public importadora crearImportadora() {
        System.out.println("Factory: Seleccionando importador CSV...");
        return new csvimportadora();
    }
}