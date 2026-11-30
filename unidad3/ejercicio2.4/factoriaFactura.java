public abstract class factoriaFactura {
    public abstract factura crearFactura(String cliente, double subtotal, double impuesto);

    public boolean emitir(String cliente, double subtotal, double impuesto) {
        factura f = crearFactura(cliente, subtotal, impuesto);
        if (f == null) {
            System.out.println("Error: No se pudo crear el generador de factura.");
            return false;
        }

        if (!f.validar()) {
            System.out.println("Validación fallida. Emisión abortada.");
            return false;
        }

        System.out.println("Factura emitida exitosamente:");
        System.out.println(f.generar());
        return true;
    }
}