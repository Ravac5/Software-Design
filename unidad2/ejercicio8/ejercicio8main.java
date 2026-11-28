public class ejercicio8main {
    public static void main(String[] args) {
        PaymentGateway gateway = PaymentGatewayImpl.getInstance();
        CheckoutService checkout = new CheckoutService(gateway);
        checkout.checkout("Test", 100);
        checkout.checkout("", 100);
        checkout.checkout("Test", -100);

    }
}
