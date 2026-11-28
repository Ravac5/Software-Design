public interface PaymentGateway {
    boolean pay(String account, double amount);
}
