public class facturaPDF implements factura {
    private final String cliente;
    private final double subtotal;
    private final double impuesto;

    public facturaPDF(String cliente, double subtotal, double impuesto) {
        this.cliente = cliente;
        this.subtotal = subtotal;
        this.impuesto = impuesto;
    }

    @Override
    public String generar() {
        return "Factura PDF para " + cliente + "\nSubtotal: $" + subtotal + "\nImpuesto: $" + impuesto + "\nTotal: $" + (subtotal + impuesto) + "\nFormato: PDF con firma digital";
    }

    @Override
    public boolean validar() {
        boolean valido = true;
        if (cliente == null || cliente.isEmpty()) {
            System.out.println("Validación PDF: Error - Cliente vacío");
            valido = false;
        }
        if (subtotal <= 0) {
            System.out.println("Validación PDF: Error - Subtotal debe ser mayor a 0");
            valido = false;
        }
        if (impuesto < 0) {
            System.out.println("Validación PDF: Error - Impuesto no puede ser negativo");
            valido = false;
        }
        return valido;
    }
}