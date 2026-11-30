public class facturaTicket implements factura {
    private final String cliente;
    private final double subtotal;
    private final double impuesto;

    public facturaTicket(String cliente, double subtotal, double impuesto) {
        this.cliente = cliente;
        this.subtotal = subtotal;
        this.impuesto = impuesto;
    }

    @Override
    public String generar() {
        return "Ticket de Caja para " + cliente + "\nItems: $" + subtotal + "\nImpuesto: $" + impuesto + "\nTotal: $" + (subtotal + impuesto) + "\nFormato: Ticket de papel";
    }

    @Override
    public boolean validar() {
        boolean valido = true;
        if (cliente == null || cliente.isEmpty()) {
            System.out.println("Validación Ticket: Error - Cliente vacío");
            valido = false;
        }
        if (subtotal <= 0) {
            System.out.println("Validación Ticket: Error - Subtotal debe ser mayor a 0");
            valido = false;
        }
        if (impuesto < 0) {
            System.out.println("Validación Ticket: Error - Impuesto no puede ser negativo");
            valido = false;
        }
        return valido;
    }
}