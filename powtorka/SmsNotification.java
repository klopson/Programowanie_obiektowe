

public class SmsNotification extends Notification implements Loggable {


    public SmsNotification(String recipient, int createdAt) {
        super(recipient, createdAt);
    }

    @Override
    public String send() {
        return "Sms sent";
    }

    @Override
    public String log() {
        return "logged";
    }
}
