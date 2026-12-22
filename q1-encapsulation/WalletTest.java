// Name: Nyansah Richard
// Student ID: 22469118
// Question 1: Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Mensah", "0557654321", "5678");

        // Test valid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(3000));

        // Test invalid deposit
        System.out.println("Invalid deposit: " + wallet1.deposit(-500));

        // Test withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "0000"));

        // Test successful withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(500, "1234"));

        // Test successful transfer
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 1000, "1234"));

        // Test withdrawal exceeding balance
        System.out.println("Too-large withdrawal: " + wallet1.withdraw(5000, "1234"));

        // Test daily withdrawal limit
        System.out.println("Daily limit breach: " + wallet1.withdraw(4000, "1234"));

        // Test PIN change
        System.out.println("PIN change: " + wallet1.changePin("1234", "4321"));

        // Test invalid phone number
        try {
            MoMoWallet wallet3 = new MoMoWallet("John Mensah", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        // Display final wallet details
        System.out.println("\nFinal wallet details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}