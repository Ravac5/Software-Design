public class ejercicio8main {
    public static void main(String[] args) {
        System.out.println("=== Refactorización hacia Factory Method ===\n");

        // Antes: lógica con condicionales anidados
        // String tipo = "ZIP";
        // compresor c = null;
        // if (tipo.equals("ZIP")) { c = new zipCompresor(); }
        // else if (tipo.equals("TAR")) { c = new tarCompresor(); }
        // else if (tipo.equals("GZ")) { c = new gzCompresor(); }
        // c.comprimir("documentos.tar");

        // Después: usando Factory Method
        System.out.println("Opción 1: Compresor ZIP");
        factoradeCompresion factory1 = new zipFactory();
        factory1.procesarCompresion("informes.zip");

        System.out.println("Opción 2: Compresor TAR");
        factoradeCompresion factory2 = new tarFactory();
        factory2.procesarCompresion("archivos.tar");

        System.out.println("Opción 3: Compresor GZ");
        factoradeCompresion factory3 = new gzFactory();
        factory3.procesarCompresion("backup.gz");
    }
}
