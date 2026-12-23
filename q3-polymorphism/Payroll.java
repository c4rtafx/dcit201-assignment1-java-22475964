// Kofi Acheampong | Student ID: 22475964 | Question 3
import java.util.Locale;

public class Payroll {

    private static final double DEFAULT_BONUS_PERCENT = 10;

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Overloaded: same name, different parameter lists (compile-time polymorphism).
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, DEFAULT_BONUS_PERCENT);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return String.format(Locale.US, "%s worked %.1f hours",
                    hourly.getName(), hourly.getHoursWorked());
        }
        if (e instanceof CommissionEmployee commission) {
            return String.format(Locale.US, "%s sold GHS %.2f",
                    commission.getName(), commission.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount";
    }
}
