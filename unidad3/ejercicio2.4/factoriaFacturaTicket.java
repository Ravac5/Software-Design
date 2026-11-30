public class factoriaFacturaTicket extends factoriaFactura {
    @Override
    public factura crearFactura(String cliente, double subtotal, double impuesto) {
        System.out.println("Factory Ticket: Creando generador de factura Ticket...");
        return new facturaTicket(cliente, subtotal, impuesto);
    }
}