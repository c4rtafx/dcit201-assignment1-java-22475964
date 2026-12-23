// Kofi Acheampong | Student ID: 22475964 | Question 4
public class SmsNotification extends Notification implements Schedulable {

    private static final int CHARS_PER_SMS = 160;
    private static final double COST_PER_SMS = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String number = getRecipient();
        return number != null && number.matches("0[0-9]{9}");
    }

    // GHS 0.05 for every 160 characters or part of 160.
    @Override
    public double getCost() {
        int messages = (getMessage().length() + CHARS_PER_SMS - 1) / CHARS_PER_SMS;
        return messages * COST_PER_SMS;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " for " + dateTime;
    }
}
