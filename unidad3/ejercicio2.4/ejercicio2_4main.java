public class ejercicio2_4main {
    public static void main(String[] args) {
        System.out.println("=== Fábrica de Generadores de Facturas Comerciales ===\n");

        // Cliente: solicita el tipo de factura deseado
        // La fábrica base combina validación interna con creación del objeto

        System.out.println("Opción 1: Factura PDF");
        factoriaFactura factoryPDF = new factoriaFacturaPDF();
        factoryPDF.emitir("Empresa XYZ", 250.50, 45.25);

        System.out.println();

        System.out.println("Opción 2: Factura Ticket");
        factoriaFactura factoryTicket = new factoriaFacturaTicket();
        factoryTicket.emitir("Cliente Individual", 75.00, 12.00);

        System.out.println();

        // Test: validación fallida (cliente vacío)
        System.out.println("Opción 3: Validación fallida (cliente vacío)");
        factoriaFactura factoryInvalid = new factoriaFacturaPDF();
        factoryInvalid.emitir("", 0.00, 0.00);
    }
}