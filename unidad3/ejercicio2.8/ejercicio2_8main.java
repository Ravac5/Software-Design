public class ejercicio2_8main {
    public static void main(String[] args) {
        System.out.println("=== Refactorización hacia Factory Method ===\n");

        // Antes: lógica con condicionales anidados
        // String formato = "CSV";
        // importadora imp = null;
        // if (formato.equals("CSV")) { imp = new csvimportadora(); }
        // else if (formato.equals("XML")) { imp = new xmlimportadora(); }
        // else if (formato.equals("JSON")) { imp = new jsonimportadora(); }
        // imp.importar("datos.txt");

        // Después: usando Factory Method
        System.out.println("Opción 1: Importador CSV");
        factoradeImportadora factory1 = new factoracsv();
        factory1.procesarImportacion("datos.csv");

        System.out.println();
        System.out.println("Opción 2: Importador XML");
        factoradeImportadora factory2 = new factoraxml();
        factory2.procesarImportacion("datos.xml");

        System.out.println();
        System.out.println("Opción 3: Importador JSON");
        factoradeImportadora factory3 = new factorajson();
        factory3.procesarImportacion("datos.json");

        System.out.println();
        System.out.println("=== Validación de principios ===");
        System.out.println("Separación de responsabilidades: Lógica de selección en factorias,");
        System.out.println("lógica de lectura en los importadores concretos.");
        System.out.println("Principio de responsabilidad única cumplido.");
        System.out.println("================================================");
    }
}