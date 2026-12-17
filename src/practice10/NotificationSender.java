package practice10;

public abstract class NotificationSender {
    private final String recipient;

    public NotificationSender(String recipient) {
        this.recipient = (recipient == null || recipient.isBlank()) ? "Отримувач" : recipient.trim();
    }

    public abstract String send(String message);

    public String getRecipient() {
        return recipient;
    }
}
