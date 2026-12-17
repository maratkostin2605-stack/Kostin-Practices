package practice10;

public class TelegramBotSender extends NotificationSender {
    public TelegramBotSender(String recipient) {
        super(recipient);
    }

    @Override
    public String send(String message) {
        String text = message == null ? "" : message;
        return String.format("Telegram [@%s]: 🚨 *ALERT* — %s", getRecipient(), text);
    }
}
