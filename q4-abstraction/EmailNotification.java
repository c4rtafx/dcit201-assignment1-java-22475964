// Kofi Acheampong | Student ID: 22475964 | Question 4
public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    // Needs an @ (with something before it) and a . somewhere after the @.
    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        if (address == null) {
            return false;
        }
        int at = address.indexOf('@');
        return at > 0 && address.indexOf('.', at + 1) != -1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled Email to " + getRecipient() + " for " + dateTime;
    }
}
