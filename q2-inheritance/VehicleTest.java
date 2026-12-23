// Kofi Acheampong | Student ID: 22475964 | Question 2
import java.util.Locale;

public class VehicleTest {

    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5),
            new Trotro("GT-2200-25", 18, 4, "Madina to Legon"),
            new Taxi("GW-9012-24", 10, true),
            new IntercityBus("AS-3344-25", 45, 20, "STC"),
            new VipBus("GR-7788-25", 40, 30, "VIP Jeoun", true)
        };

        System.out.println("Details and fare for a 20 km trip:");
        for (Vehicle v : vehicles) {
            System.out.printf(Locale.US, "%s | Fare: GHS %.2f%n",
                    v.getDetails(), v.calculateFare(20));
        }

        System.out.println();
        check("Plain vehicle", vehicles[0].calculateFare(20), 35);      // 5 + 1.5*20
        check("Trotro", vehicles[1].calculateFare(20), 20);             // 4 + 0.8*20
        check("Taxi with A/C", vehicles[2].calculateFare(20), 48);      // (10 + 30) * 1.2
        check("Intercity bus", vehicles[3].calculateFare(20), 50);      // 20 + 1.5*20
        check("VIP bus", vehicles[4].calculateFare(20), 90);            // 50 * 1.5
        check("Taxi without A/C", new Taxi("GT-0001-26", 10, false).calculateFare(20), 40);
        check("Zero km gives the base fare", vehicles[0].calculateFare(0), 5);

        if (vehicles[2].getCapacity() != 4) {
            throw new AssertionError("A taxi must always have capacity 4");
        }
        System.out.println("PASS: Taxi capacity is always 4");

        try {
            new Vehicle("GR-0000-26", 0, 5);
            throw new AssertionError("Capacity 0 should have been rejected");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: invalid capacity rejected (" + e.getMessage() + ")");
        }
    }

    private static void check(String label, double actual, double expected) {
        if (Math.abs(actual - expected) > 0.000001) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
        System.out.println("PASS: " + label);
    }
}
