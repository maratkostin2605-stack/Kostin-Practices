package practice10;

public class EmailSender extends NotificationSender {
    private final String subject;

    public EmailSender(String recipient, String subject) {
        super(recipient);
        this.subject = (subject == null || subject.isBlank()) ? "Без теми" : subject.trim();
    }

    @Override
    public String send(String message) {
        String body = message == null ? "" : message;
        return String.format("Email -> %s | Тема: %s | Текст: %s", getRecipient(), subject, body);
    }
}
