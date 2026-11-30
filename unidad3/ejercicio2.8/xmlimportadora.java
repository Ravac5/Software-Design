public class xmlimportadora implements importadora {
    @Override
    public void importar(String archivo) {
        System.out.println("Importando archivo XML: " + archivo);
        System.out.println("Parseando estructura anidada con etiquetas.");
    }

    @Override
    public String getFormato() {
        return "XML";
    }
}