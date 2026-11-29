public class smsnotification implements notification {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending SMS notification:");
        System.out.println("From: platform-services");
        System.out.println("To: +54911xxxxxxxxx");
        System.out.println("Message: " + message);
        System.out.println("SMS sent successfully.");
    }
}
