// Kofi Acheampong | Student ID: 22475964 | Question 3
import java.util.Locale;

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua", "S001", 3500),
            new HourlyEmployee("Yaw", "H002", 20, 170),
            new CommissionEmployee("Esi", "C003", 2000, 10000, 0.05),
            new Intern("Kweku", "I004")
        };

        System.out.println("Staff:");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf(Locale.US, "%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf(Locale.US, "Default bonus (10%%) for Akosua: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf(Locale.US, "15%% bonus for Akosua: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nDescriptions:");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println("\nChecks:");
        check("Hourly, exactly 160 hours (no overtime)",
                new HourlyEmployee("T", "T1", 20, 160).calculatePay(), 3200);
        check("Hourly, 161 hours (1 overtime hour)",
                new HourlyEmployee("T", "T2", 20, 161).calculatePay(), 3230);
        check("Hourly, 0 hours", new HourlyEmployee("T", "T3", 20, 0).calculatePay(), 0);
        check("Commission pay", staff[2].calculatePay(), 2500);
        check("Intern stipend", staff[3].calculatePay(), 1200);
        check("Total payroll", Payroll.totalPayroll(staff), 10700);
        check("Default bonus", Payroll.calculateBonus(staff[0]), 350);
        check("15 percent bonus", Payroll.calculateBonus(staff[0], 15), 525);

        try {
            new HourlyEmployee("Bad", "B1", 20, -5);
            throw new AssertionError("Negative hours should have been rejected");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS: negative hours rejected");
        }
    }

    private static void check(String label, double actual, double expected) {
        if (Math.abs(actual - expected) > 0.000001) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
        System.out.println("PASS: " + label);
    }
}
