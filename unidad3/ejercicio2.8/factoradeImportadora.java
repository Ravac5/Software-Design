public abstract class factoradeImportadora {
    public abstract importadora crearImportadora();

    public void procesarImportacion(String archivo) {
        importadora imp = crearImportadora();
        if (imp == null) {
            System.out.println("Error: No se pudo crear el importador.");
            return;
        }
        System.out.println("Iniciando importación con formato: " + imp.getFormato());
        imp.importar(archivo);
        System.out.println("Importación finalizada.\n");
    }
}