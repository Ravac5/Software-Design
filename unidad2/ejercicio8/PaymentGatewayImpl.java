public class PaymentGatewayImpl implements PaymentGateway {

    private static volatile PaymentGatewayImpl instance;

    private PaymentGatewayImpl() {}

    public static PaymentGateway getInstance() {
        if (instance != null) {
            return instance;
        }
        synchronized (PaymentGatewayImpl.class) {
            if (instance == null) {
                instance = new PaymentGatewayImpl();
            }
            return instance;
        }
    }

    @Override
    public boolean pay(String account, double amount) {
        if (amount > 0 && account != null && !account.isBlank()){
            return true;
        } else {
            return false;
        }
    }
}
