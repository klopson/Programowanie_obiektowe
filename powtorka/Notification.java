public abstract class Notification {
    public String recipient;
    public int createdAt;

    public Notification(String recipient, int createdAt) {
        this.recipient = recipient;
        this.createdAt = createdAt;
    }

    public abstract String send();


}
