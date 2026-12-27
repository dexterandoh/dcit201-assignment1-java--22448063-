import java.util.Locale;

// Name: Dexter kojo Andoh
// Student ID: 22448063
// Question 1

public class MoMoWallet {

    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private int transactionCount;
    private double withdrawnToday;

    public static final double DAILY_LIMIT = 5000.0;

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

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Invalid owner name.");
        }
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("Invalid PIN.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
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
        if (!isAuthorized(pin) || !canDebit(amount)) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet recipient, double amount, String pin) {
        if (recipient == null || recipient == this
                || !isAuthorized(pin) || !canDebit(amount)
                || !Double.isFinite(recipient.balance + amount)) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        recipient.balance += amount;
        recipient.transactionCount++;
        return true;
    }

    public boolean changePin(String currentPin, String newPin) {
        if (!isAuthorized(currentPin) || !isValidPin(newPin)) {
            return false;
        }

        pin = newPin;
        return true;
    }

    @Override
    public String toString() {
        return String.format(
                Locale.ROOT,
                "MoMoWallet{ownerName='%s', phoneNumber='%s', balance=%.2f, transactionCount=%d}",
                ownerName,
                maskPhoneNumber(),
                balance,
                transactionCount
        );
    }

    private boolean canDebit(double amount) {
        return isValidAmount(amount)
                && amount <= balance
                && amount <= DAILY_LIMIT - withdrawnToday;
    }

    private boolean isAuthorized(String candidatePin) {
        return pin.equals(candidatePin);
    }

    private static boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    private String maskPhoneNumber() {
        return "******" + phoneNumber.substring(6);
    }
}