class ejercicio2_10main {
    public static void main(String[] args) {
        System.out.println("=== Sistema Empresarial de Emisión de Títulos de Propiedad ===\n");

        // Cliente: solicita la creación de un título de propiedad indicando la jurisdicción
        // La factoría valida los datos y crea el documento apropiado

        System.out.println("Option 1: Federal Title Deed");
        factoradiaTitulo factoryMX = new factoriaTituloFederal();
        tituloPropiedad tf1 = factoryMX.crearTitulo();
        if (factoryMX.validarDatosObligatorios("Federal", "ID-12345", "2024-01-15")) {
            System.out.println("Validation passed for Federal.");
            System.out.println("Validation Code: " + tf1.getCodigoValidacion());
            System.out.println("Digital Signature: " + tf1.getFirmaDigital());
            System.out.println("Document Format: " + tf1.getFormatoDocumento());
            System.out.println("Integrity Valid: " + tf1.validarIntegridad());
        }
        System.out.println();

        System.out.println("Option 2: State Title Deed");
        factoradiaTitulo factoryAR = new factoriaTituloEstatal();
        tituloPropiedad tf2 = factoryAR.crearTitulo();
        if (factoryAR.validarDatosObligatorios("State", "ID-67890", "2024-01-15")) {
            System.out.println("Validation passed for State.");
            System.out.println("Validation Code: " + tf2.getCodigoValidacion());
            System.out.println("Digital Signature: " + tf2.getFirmaDigital());
            System.out.println("Document Format: " + tf2.getFormatoDocumento());
            System.out.println("Integrity Valid: " + tf2.validarIntegridad());
        }
        System.out.println();

        // Test: validación fallida - datos faltantes
        System.out.println("Option 3: Invalid data test (missing jurisdiction)");
        factoradiaTitulo factoryInvalid = new factoriaTituloFederal();
        if (!factoryInvalid.validarDatosObligatorios("", "ID-12345", "2024-01-15")) {
            System.out.println("correctly rejected: Empty jurisdiction");
        }
    }
}
