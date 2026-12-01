import jdk.jshell.execution.LoaderDelegate;

public class EmailNotification extends Notification implements Loggable {


    public EmailNotification(String recipient, int createdAt) {
        super(recipient, createdAt);
    }

    @Override
    public String send() {
        return "Created Email";
    }

    @Override
    public String log() {
        return "Logged";
    }
}
