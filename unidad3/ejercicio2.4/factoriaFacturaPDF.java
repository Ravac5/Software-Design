public class factoriaFacturaPDF extends factoriaFactura {
    @Override
    public factura crearFactura(String cliente, double subtotal, double impuesto) {
        System.out.println("Factory PDF: Creando generador de factura PDF...");
        return new facturaPDF(cliente, subtotal, impuesto);
    }
}