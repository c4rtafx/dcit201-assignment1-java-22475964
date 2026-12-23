// Kofi Acheampong | Student ID: 22475964 | Question 1
import java.util.Locale;

public class MoMoWallet {

    public static final double DAILY_LIMIT = 5000.0;

    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException(
                    "Phone number must have 10 digits and start with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // Helpers so the same rules are not repeated in every method.
    private static boolean isValidPin(String value) {
        return value != null && value.matches("[0-9]{4}");
    }

    // Rejects zero, negatives, NaN and infinity.
    private static boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    private boolean pinMatches(String entered) {
        return pin.equals(entered);
    }

    public boolean deposit(double amount) {
        if (!isValidAmount(amount) || !Double.isFinite(balance + amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!pinMatches(pin)
                || !isValidAmount(amount)
                || amount > balance
                || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this || !isValidAmount(amount)) {
            return false;
        }
        // Make sure the receiver can accept the money before anything moves,
        // so we never take money from the sender and then fail to deliver it.
        if (!Double.isFinite(to.balance + amount)) {
            return false;
        }
        // Reuse withdraw() and deposit() so every rule (PIN, balance, daily
        // limit, transaction count) is applied in one place only.
        if (!withdraw(amount, pin)) {
            return false;
        }
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pinMatches(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // Getters only. There is deliberately no setBalance() and no getPin().
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    // 0241234567 -> 024****567
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}
