public class emailnotification implements notification {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending email notification:");
        System.out.println("From: platform@services.com");
        System.out.println("To: user@example.com");
        System.out.println("Subject: Alert");
        System.out.println("Message: " + message);
        System.out.println("Email sent successfully.");
    }
}
