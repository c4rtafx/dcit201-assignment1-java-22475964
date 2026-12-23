// Kofi Acheampong | Student ID: 22475964 | Question 4
import java.util.Locale;

public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // Valid ones
        service.add(new SmsNotification("0241234567", "Your registration has been approved."));
        service.add(new SmsNotification("0209876543", "A".repeat(161))); // longer than 160
        service.add(new EmailNotification("student@ug.edu.gh", "Please check the faculty notice board."));
        service.add(new PushNotification("tok_abcdefgh123", "You have a new message."));

        // Invalid recipients
        service.add(new SmsNotification("12345", "Invalid phone number."));
        service.add(new EmailNotification("student@ug", "No dot after the @."));
        service.add(new PushNotification("tok_short", "Token is too short."));

        // Missing message
        service.add(new SmsNotification("0241234567", null));

        System.out.println("Sending all notifications:");
        double total = service.sendAll();
        System.out.printf(Locale.US, "Total cost: GHS %.2f%n", total);

        System.out.println("\nScheduling for 2027-01-10 09:00:");
        service.scheduleAll("2027-01-10 09:00");

        System.out.println("\nChecks:");
        check("SMS cost, 0 characters", new SmsNotification("0241234567", "").getCost(), 0.00);
        check("SMS cost, 160 characters", new SmsNotification("0241234567", "A".repeat(160)).getCost(), 0.05);
        check("SMS cost, 161 characters", new SmsNotification("0241234567", "A".repeat(161)).getCost(), 0.10);
        check("SMS cost, 320 characters", new SmsNotification("0241234567", "A".repeat(320)).getCost(), 0.10);
        check("SMS cost, 321 characters", new SmsNotification("0241234567", "A".repeat(321)).getCost(), 0.15);
        check("Total cost of valid notifications", total, 0.15);

        expectInvalid("SMS number too short", new SmsNotification("123", "Hi"));
        expectInvalid("SMS number not starting with 0", new SmsNotification("1241234567", "Hi"));
        expectInvalid("Email with no @", new EmailNotification("student.ug.edu.gh", "Hi"));
        expectInvalid("Email with no dot after @", new EmailNotification("a.b@ug", "Hi"));
        expectInvalid("Email with nothing before @", new EmailNotification("@ug.edu", "Hi"));
        expectInvalid("Push token without tok_", new PushNotification("abc_abcdefgh123", "Hi"));
        expectInvalid("Push token too short", new PushNotification("tok_short", "Hi"));
        expectInvalid("Null recipient", new EmailNotification(null, "Hi"));
    }

    private static void check(String label, double actual, double expected) {
        if (Math.abs(actual - expected) > 0.000001) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
        System.out.println("PASS: " + label);
    }

    private static void expectInvalid(String label, Notification n) {
        if (n.isValidRecipient()) {
            throw new AssertionError(label + ": recipient was wrongly accepted");
        }
        System.out.println("PASS: rejected - " + label);
    }
}
