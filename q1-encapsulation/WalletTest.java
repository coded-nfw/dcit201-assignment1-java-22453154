// Name: Nana Fosu Wiafe | Student ID: 22453154 | Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Valid deposit (6000): " + ama.deposit(6000));
        System.out.println("Invalid deposit (-100): " + ama.deposit(-100));
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(500, "0000"));
        System.out.println("Successful withdraw (1000): " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer 500 to Kwame: " + ama.transfer(kwame, 500, "1234"));
        System.out.println("Withdraw more than balance (9000): " + ama.withdraw(9000, "1234"));
        System.out.println("Withdraw breaking daily limit (4000): " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN (1234 -> 5678): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with old PIN (should fail): " + ama.withdraw(100, "1234"));

        try {
            new MoMoWallet("Bad User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println("\nFinal Wallets:");
        System.out.println(ama);
        System.out.println(kwame);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kwame transactions: " + kwame.getTransactionCount());
    }
}