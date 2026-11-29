public class emailfactory extends notificationfactory {
    @Override
    public notification createNotification() {
        System.out.println("Creating email notification...");
        return new emailnotification();
    }
}
