// Name: Dexter kojo Andoh
// Student ID: 22448063
// Question 1

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet wallet = new MoMoWallet(
                "Dexter kojo Andoh",
                "0505369800",
                "1234"
        );

        check(wallet.getBalance() == 0.0 && wallet.getTransactionCount() == 0,
                "new wallet starts with zero balance and transactions");

        check(wallet.deposit(1000.0), "valid deposit succeeds");
        check(wallet.getBalance() == 1000.0 && wallet.getTransactionCount() == 1,
                "deposit updates balance and transaction count");

        check(wallet.withdraw(200.0, "1234"), "valid withdrawal succeeds");
        check(wallet.getBalance() == 800.0 && wallet.getTransactionCount() == 2,
                "withdrawal updates balance and transaction count");

        check(!wallet.withdraw(100.0, "9999"), "wrong PIN is rejected");
        check(!wallet.withdraw(900.0, "1234"), "insufficient funds are rejected");
        check(!wallet.deposit(-50.0), "negative deposit is rejected");
        check(!wallet.deposit(Double.NaN), "NaN deposit is rejected");
        check(!wallet.deposit(Double.POSITIVE_INFINITY), "infinite deposit is rejected");
        check(!wallet.withdraw(-20.0, "1234"), "negative withdrawal is rejected");
        check(wallet.getBalance() == 800.0 && wallet.getTransactionCount() == 2,
                "failed operations do not change wallet state");

        check(!wallet.changePin("9999", "5678"), "wrong current PIN cannot change PIN");
        check(!wallet.changePin("1234", "56x8"), "malformed new PIN is rejected");
        check(wallet.changePin("1234", "5678"), "valid PIN change succeeds");
        check(!wallet.withdraw(50.0, "1234"), "old PIN stops working after change");
        check(wallet.withdraw(50.0, "5678"), "new PIN authorizes withdrawal");

        MoMoWallet recipient = new MoMoWallet("Recipient", "0241234567", "4321");
        check(wallet.transfer(recipient, 250.0, "5678"), "valid transfer succeeds");
        check(wallet.getBalance() == 500.0 && wallet.getTransactionCount() == 4,
                "transfer debits sender and records its transaction");
        check(recipient.getBalance() == 250.0 && recipient.getTransactionCount() == 1,
                "transfer credits recipient and records its transaction");
        check(!wallet.transfer(wallet, 10.0, "5678"), "self-transfer is rejected");
        check(!wallet.transfer(recipient, 10.0, "wrong"), "transfer with wrong PIN is rejected");
        check(!wallet.transfer(null, 10.0, "5678"), "transfer to null recipient is rejected");

        MoMoWallet dailyLimitWallet = new MoMoWallet("Daily Limit", "0201234567", "1111");
        check(dailyLimitWallet.deposit(6000.0), "daily-limit test wallet is funded");
        check(dailyLimitWallet.withdraw(4000.0, "1111"), "withdrawal below daily limit succeeds");
        check(dailyLimitWallet.withdraw(1000.0, "1111"), "withdrawal up to daily limit succeeds");
        check(!dailyLimitWallet.withdraw(1.0, "1111"), "withdrawal over daily limit is rejected");
        check(dailyLimitWallet.getBalance() == 1000.0
                        && dailyLimitWallet.getTransactionCount() == 3,
                "daily-limit rejection leaves wallet state unchanged");

        MoMoWallet overflowWallet = new MoMoWallet("Overflow", "0271234567", "2222");
        check(overflowWallet.deposit(Double.MAX_VALUE), "largest finite deposit succeeds");
        check(!overflowWallet.deposit(Double.MAX_VALUE), "deposit that overflows balance is rejected");
        check(overflowWallet.getBalance() == Double.MAX_VALUE
                        && overflowWallet.getTransactionCount() == 1,
                "overflow rejection leaves wallet state unchanged");

        String walletDescription = wallet.toString();
        check(walletDescription.contains("phoneNumber='******9800'")
                        && !walletDescription.contains("0505369800")
                        && !walletDescription.contains("5678"),
                "toString masks phone number and does not expose PIN");

        check(rejectsInvalidConstruction("12345", "1234"),
                "constructor rejects malformed phone number");
        check(rejectsInvalidConstruction("0505369800", "12x4"),
                "constructor rejects malformed PIN");

        System.out.println("All MoMoWallet tests passed.");
    }

    private static void check(boolean passed, String description) {
        if (!passed) {
            throw new AssertionError(description);
        }
        System.out.println("PASS: " + description);
    }

    private static boolean rejectsInvalidConstruction(String phoneNumber, String pin) {
        try {
            new MoMoWallet("Test User", phoneNumber, pin);
            return false;
        } catch (IllegalArgumentException ex) {
            return true;
        }
    }
}
