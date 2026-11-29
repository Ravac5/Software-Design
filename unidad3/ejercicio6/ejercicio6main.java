public class ejercicio6main {
    public static void main(String[] args) {
        System.out.println("=== Procesando pagos en Comercio Electrónico ===\n");

        // Cliente indica tipo de pago deseado, la fábrica crea la instancia
        fabricaMetodoPago factory1 = new tarjetaCreditoFactory();
        metodoPago pago1 = factory1.crearMetodoPago();
        System.out.println("Pago 1 - " + pago1.generarComprobante() + ": ");
        factory1.validarMonto(200.00, pago1);
        System.out.println();

        fabricaMetodoPago factory2 = new transferenciaBancariaFactory();
        metodoPago pago2 = factory2.crearMetodoPago();
        System.out.println("Pago 2 - " + pago2.generarComprobante() + ": ");
        factory2.validarMonto(50.00, pago2); // Monto menor al mínimo
        System.out.println();

        factory2.validarMonto(150.00, pago2); // Monto mayor al mínimo
        System.out.println();

        fabricaMetodoPago factory3 = new monederoDigitalFactory();
        metodoPago pago3 = factory3.crearMetodoPago();
        System.out.println("Pago 3 - " + pago3.generarComprobante() + ": ");
        factory3.validarMonto(5.00, pago3); // Monto menor al mínimo
        System.out.println();

        factory3.validarMonto(50.00, pago3); // Monto mayor al mínimo
    }
}
