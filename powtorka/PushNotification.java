public class PushNotification extends Notification {

    public PushNotification(String recipient, int createdAt) {
        super(recipient, createdAt);
    }

    @Override
    public String send() {
        return "Notification sent";
    }
}
