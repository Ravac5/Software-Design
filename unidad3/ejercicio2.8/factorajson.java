public class factorajson extends factoradeImportadora {
    @Override
    public importadora crearImportadora() {
        System.out.println("Factory: Seleccionando importador JSON...");
        return new jsonimportadora();
    }
}