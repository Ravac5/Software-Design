public class tarjetaCreditoFactory extends fabricaMetodoPago {
    @Override
    public metodoPago crearMetodoPago() {
        System.out.println("Fabricando método de pago: Tarjeta de Crédito");
        return new tarjetaCredito();
    }
}
