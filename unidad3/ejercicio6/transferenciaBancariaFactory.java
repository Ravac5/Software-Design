public class transferenciaBancariaFactory extends fabricaMetodoPago {
    @Override
    public metodoPago crearMetodoPago() {
        System.out.println("Fabricando método de pago: Transferencia Bancaria");
        return new transferenciaBancaria();
    }
}
