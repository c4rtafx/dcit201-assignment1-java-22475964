// Kofi Acheampong | Student ID: 22475964 | Question 3
import java.util.Locale;

public class Employee {

    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        if (monthlySalary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    // Uses the methods, not the fields, so every subclass prints its own
    // role and its own pay.
    @Override
    public String toString() {
        return String.format(Locale.US, "%s | %s | %s | GHS %.2f",
                getStaffId(), getName(), getRole(), calculatePay());
    }
}
