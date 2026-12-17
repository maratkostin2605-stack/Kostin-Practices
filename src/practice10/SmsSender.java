package practice10;

public class SmsSender extends NotificationSender {
    private static final int MAX_SMS_LENGTH = 70;

    public SmsSender(String recipient) {
        super(recipient);
    }

    @Override
    public String send(String message) {
        String text = message == null ? "" : message;
        if (text.length() > MAX_SMS_LENGTH) {
            text = text.substring(0, MAX_SMS_LENGTH);
        }
        return String.format("SMS -> %s: %s", getRecipient(), text);
    }
}
