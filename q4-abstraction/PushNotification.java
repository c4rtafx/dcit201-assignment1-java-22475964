// Kofi Acheampong | Student ID: 22475964 | Question 4
// Not Schedulable on purpose: push notifications are sent straight away.
public class PushNotification extends Notification {

    private static final String TOKEN_PREFIX = "tok_";
    private static final int MIN_TOKEN_LENGTH = 12;

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        return token != null
                && token.startsWith(TOKEN_PREFIX)
                && token.length() >= MIN_TOKEN_LENGTH;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
