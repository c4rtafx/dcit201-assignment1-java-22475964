// Kofi Acheampong | Student ID: 22475964 | Question 2
public class IntercityBus extends Vehicle {

    private final String company;

    public IntercityBus(String reg, int capacity, double baseFare, String company) {
        super(reg, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // calculateFare() is not overridden: an intercity bus uses the normal fare.
    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
