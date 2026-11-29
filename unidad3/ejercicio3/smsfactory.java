public class smsfactory extends notificationfactory {
    @Override
    public notification createNotification() {
        System.out.println("Creating SMS notification...");
        return new smsnotification();
    }
}
