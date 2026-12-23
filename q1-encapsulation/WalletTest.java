// Kofi Acheampong | Student ID: 22475964 | Question 1
public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Valid deposit of 6000: " + ama.deposit(6000));
        System.out.println("Deposit of 0 (should fail): " + ama.deposit(0));
        System.out.println("Deposit of -50 (should fail): " + ama.deposit(-50));
        System.out.println("Deposit of NaN (should fail): " + ama.deposit(Double.NaN));

        System.out.println("\n--- Withdrawals ---");
        System.out.println("Wrong PIN (should fail): " + ama.withdraw(200, "9999"));
        System.out.println("Withdraw 1000 with right PIN: " + ama.withdraw(1000, "1234"));
        System.out.println("Withdraw 99999, more than balance (should fail): "
                + ama.withdraw(99999, "1234"));
        System.out.println("Withdraw 4500, over daily limit (should fail): "
                + ama.withdraw(4500, "1234"));

        System.out.println("\n--- Transfers ---");
        System.out.println("Transfer 500 to Kojo: " + ama.transfer(kojo, 500, "1234"));
        System.out.println("Transfer with wrong PIN (should fail): "
                + ama.transfer(kojo, 100, "0000"));
        System.out.println("Transfer to self (should fail): " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null (should fail): " + ama.transfer(null, 10, "1234"));

        System.out.println("\n--- PIN change ---");
        System.out.println("Change PIN 1234 -> 2468: " + ama.changePin("1234", "2468"));
        System.out.println("Old PIN now rejected: " + ama.withdraw(10, "1234"));
        System.out.println("New PIN accepted: " + ama.withdraw(10, "2468"));
        System.out.println("Change to a 2-digit PIN (should fail): " + ama.changePin("2468", "12"));
        System.out.println("Change with wrong old PIN (should fail): "
                + ama.changePin("0000", "1357"));

        System.out.println("\n--- Daily limit edge cases ---");
        MoMoWallet limit = new MoMoWallet("Limit Test", "0271112223", "1111");
        limit.deposit(6000);
        System.out.println("Withdraw exactly 5000: " + limit.withdraw(5000, "1111"));
        System.out.println("Then withdraw 1 more (should fail): " + limit.withdraw(1, "1111"));

        MoMoWallet low = new MoMoWallet("Low Balance", "0261112223", "2222");
        low.deposit(100);
        System.out.println("Transfer 200 with only 100 (should fail): "
                + low.transfer(kojo, 200, "2222"));

        System.out.println("\n--- Invalid wallets ---");
        try {
            new MoMoWallet("Bad Phone", "123", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0251112223", "12A4");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("  ", "0251112223", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Empty name caught: " + e.getMessage());
        }

        System.out.println("\n--- Final state ---");
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Transactions: Ama = " + ama.getTransactionCount()
                + ", Kojo = " + kojo.getTransactionCount());
    }
}
