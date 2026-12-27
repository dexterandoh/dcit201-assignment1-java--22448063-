// Name: Dexter kojo Andoh
// Student ID: 22448063
// Question 1

public class WalletTest {

    public static void main(String[] args) {

        // Create a MoMoWallet object
        MoMoWallet wallet = new MoMoWallet(
            "Dexter kojo Andoh",
            "0505369800",
            "1234"
        );

        // Test 1: Deposit
        System.out.println("TEST 1: Deposit");
        System.out.println(wallet.deposit(1000.0));

        // Test 2: Successful withdrawal
        System.out.println("TEST 2: Withdrawal");
        System.out.println(wallet.withdraw(200.0, "1234"));

        // Test 3: Incorrect PIN
        System.out.println("TEST 3: Wrong PIN");
        System.out.println(wallet.withdraw(100.0, "9999"));

        // Test 4: Insufficient balance
        System.out.println("TEST 4: Insufficient Balance");
        System.out.println(wallet.withdraw(2000.0, "1234"));

        // Test 5: Invalid deposit
        System.out.println("TEST 5: Invalid Deposit");
        System.out.println(wallet.deposit(-50.0));

        // Test 6: Invalid withdrawal
        System.out.println("TEST 6: Invalid Withdrawal");
        System.out.println(wallet.withdraw(-20.0, "1234"));
    }
}
