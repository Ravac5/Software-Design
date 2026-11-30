public class factorajson extends factoriaImportadora {
    @Override
    public importadora crearImportadora() {
        System.out.println("Factory: Seleccionando importador JSON...");
        return new jsonimportadora();
    }
}