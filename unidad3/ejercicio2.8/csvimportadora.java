public class csvimportadora implements importadora {
    @Override
    public void importar(String archivo) {
        System.out.println("Importando archivo CSV: " + archivo);
        System.out.println("Parseando datos de columnas separadas por comas.");
    }

    @Override
    public String getFormato() {
        return "CSV";
    }
}