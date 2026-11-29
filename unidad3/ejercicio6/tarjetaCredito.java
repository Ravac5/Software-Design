public class tarjetaCredito implements metodoPago {
    @Override
    public String procesarPago(double monto) {
        double recargo = monto * 0.05;
        double total = monto + recargo;
        System.out.println("Procesando pago con Tarjeta de Crédito");
        System.out.println("Monto base: $" + monto);
        System.out.println("Recargo 5%: $" + recargo);
        System.out.println("Total cobrado: $" + total);
        return "COMPROBANTE-TC-" + System.currentTimeMillis();
    }

    @Override
    public String generarComprobante() {
        return "Comprobante de pago con Tarjeta de Crédito";
    }
}
