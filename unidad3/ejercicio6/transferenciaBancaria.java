public class transferenciaBancaria implements metodoPago {
    @Override
    public String procesarPago(double monto) {
        if (monto < 100) {
            System.out.println("Error: Monto mínimo para transferencia bancaria es $100");
            return "FALLIDO";
        }
        System.out.println("Procesando pago con Transferencia Bancaria");
        System.out.println("Monto: $" + monto);
        System.out.println("Sin recargos aplicables");
        return "COMPROBANTE-TR-" + System.currentTimeMillis();
    }

    @Override
    public String generarComprobante() {
        return "Comprobante de pago por Transferencia Bancaria";
    }
}
