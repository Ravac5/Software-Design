public class CheckoutService {
    private final PaymentGateway gateway;
    public CheckoutService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void checkout(String account, double amount) {
        if (gateway.pay(account, amount)){
            System.out.println("Operacion realizada: " + account + ", monto: " + amount);
        } else {
            System.out.println("No se pudo realizar la operacion!");
        }
    }
}
