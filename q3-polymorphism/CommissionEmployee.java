// Kofi Acheampong | Student ID: 22475964 | Question 3
public class CommissionEmployee extends Employee {

    private final double salesTotal;
    private final double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        if (salesTotal < 0 || commissionRate < 0) {
            throw new IllegalArgumentException("Sales and commission rate cannot be negative.");
        }
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
