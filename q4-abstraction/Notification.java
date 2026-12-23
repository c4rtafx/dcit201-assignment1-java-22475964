// Kofi Acheampong | Student ID: 22475964 | Question 4
import java.util.Locale;

public abstract class Notification {

    private static final int PREVIEW_LENGTH = 30;

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        // A missing message is treated as empty so send() cannot crash.
        this.message = (message == null) ? "" : message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Each channel decides these three things for itself.
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: the sending steps are the same for every channel, so subclasses
    // cannot change them. They only supply the channel, validation and cost.
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED " + getChannel() + ": invalid recipient " + recipient;
        }
        String preview = message.length() > PREVIEW_LENGTH
                ? message.substring(0, PREVIEW_LENGTH) + "..."
                : message;
        return String.format(Locale.US, "%s to %s | %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
