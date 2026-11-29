public class monederoDigital implements metodoPago {
    @Override
    public String procesarPago(double monto) {
        if (monto < 10) {
            System.out.println("Error: Monto mínimo para monedero digital es $10");
            return "FALLIDO";
        }
        double recargo = monto * 0.02;
        double total = monto + recargo;
        System.out.println("Procesando pago con Monedero Digital");
        System.out.println("Monto base: $" + monto);
        System.out.println("Recargo 2%: $" + recargo);
        System.out.println("Total cobrado: $" + total);
        return "COMPROBANTE-MD-" + System.currentTimeMillis();
    }

    @Override
    public String generarComprobante() {
        return "Comprobante de pago con Monedero Digital";
    }
}
