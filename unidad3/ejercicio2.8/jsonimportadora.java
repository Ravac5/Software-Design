public class jsonimportadora implements importadora {
    @Override
    public void importar(String archivo) {
        System.out.println("Importando archivo JSON: " + archivo);
        System.out.println("Parseando pares clave-valor anidados.");
    }

    @Override
    public String getFormato() {
        return "JSON";
    }
}