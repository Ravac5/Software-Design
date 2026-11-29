public class ejercicio10main {
    public static void main(String[] args) {
        System.out.println("=== Sistema Empresarial de Emisión de Comprobantes Fiscales ===\n");

        // Cliente: solicita la creación de un comprobante fiscal indicando el país
        // La factoría valida los datos y crea el documento apropiado

        System.out.println("Option 1: Mexican CFDI");
        factoriaComprobanteFiscal factoryMX = new factoriaComprobanteMX();
        comprobanteFiscal cfdi = factoryMX.crearComprobante();
        if (factoryMX.validarDatosObligatorios("MX", "XAXX010101000", "2024-01-15")) {
            System.out.println("Validation passed for MX.");
            System.out.println("Authorization Number: " + cfdi.getNumeroAutorizacion());
            System.out.println("Digital Seal: " + cfdi.getSelloDigital());
            System.out.println("XML Format: " + cfdi.getFormatoXML().substring(0, 50) + "...");
            System.out.println("Integrity Valid: " + cfdi.validarIntegridad());
        }
        System.out.println();

        System.out.println("Option 2: Argentine AFIP");
        factoriaComprobanteFiscal factoryAR = new factoriaComprobanteAR();
        comprobanteFiscal afip = factoryAR.crearComprobante();
        if (factoryAR.validarDatosObligatorios("AR", "20-12345678-9", "2024-01-15")) {
            System.out.println("Validation passed for AR.");
            System.out.println("Authorization Number: " + afip.getNumeroAutorizacion());
            System.out.println("Digital Seal: " + afip.getSelloDigital());
            System.out.println("XML Format: " + afip.getFormatoXML().substring(0, 50) + "...");
            System.out.println("Integrity Valid: " + afip.validarIntegridad());
        }
        System.out.println();

        // Test: validación fallida - datos faltantes
        System.out.println("Option 3: Invalid data test (missing RFC)");
        factoriaComprobanteFiscal factoryInvalid = new factoriaComprobanteMX();
        if (!factoryInvalid.validarDatosObligatorios("MX", "", "2024-01-15")) {
            System.out.println("correctly rejected: Empty RFC");
        }
    }
}
