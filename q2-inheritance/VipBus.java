// Kofi Acheampong | Student ID: 22475964 | Question 2
public class VipBus extends IntercityBus {

    private static final double VIP_MULTIPLIER = 1.5;

    private final boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare, String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * VIP_MULTIPLIER;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
