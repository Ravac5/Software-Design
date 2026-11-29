public abstract class notificationfactory {
    public abstract notification createNotification();

    public void deliver(String message) {
        notification notification = createNotification();
        notification.sendMessage(message);
    }
}
