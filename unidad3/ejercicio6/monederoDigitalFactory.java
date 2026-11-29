public class monederoDigitalFactory extends fabricaMetodoPago {
    @Override
    public metodoPago crearMetodoPago() {
        System.out.println("Fabricando método de pago: Monedero Digital");
        return new monederoDigital();
    }
}
