// Name: BONSRA VANESSA OHENEWAA, Student ID: 22464441, Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit (true): " + ama.deposit(2000));
        System.out.println("Deposit of -50 (false): " + ama.deposit(-50));
        System.out.println("Wrong PIN (false): " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500 (true): " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 (true): " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to self (false): " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null (false): " + ama.transfer(null, 10, "1234"));
        System.out.println("More than balance (false): " + ama.withdraw(3000, "1234"));

        // Top up so that only the daily limit can stop the next withdrawal
        ama.deposit(6000);
        System.out.println("Over daily limit (false): " + ama.withdraw(4500, "1234"));

        System.out.println("Change PIN, wrong old PIN (false): " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN, bad new PIN (false): " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN (true): " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN no longer works (false): " + ama.withdraw(10, "1234"));
        System.out.println("New PIN works (true): " + ama.withdraw(10, "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
            System.out.println("ERROR: invalid phone was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        try {
            new MoMoWallet("Bad Pin", "0241111111", "12");
            System.out.println("ERROR: invalid PIN was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions (5): " + ama.getTransactionCount());
        System.out.println("Kofi's transactions (1): " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
