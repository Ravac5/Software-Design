public class factoracsv extends factoriaImportadora {
    @Override
    public importadora crearImportadora() {
        System.out.println("Factory: Seleccionando importador CSV...");
        return new csvimportadora();
    }
}