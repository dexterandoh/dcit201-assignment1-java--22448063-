// Name: Dexter kojo Andoh
// Student ID: 22448063
// Question 1

public class MoMoWallet {

    // Six fields
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private int transactionCount;
    private double withdrawnToday;

    // Constant
    public static final double DAILY_LIMIT = 5000.0;

    // Getter for the owner name
    public String getOwnerName() {
        return ownerName;
    }

    // Getter for the phone number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Getter for the transaction count
    public int getTransactionCount() {
        return transactionCount;
    }

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        // Validate phone number: exactly 10 digits
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number.");
        }

        // Validate PIN: exactly 4 digits
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid PIN.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.transactionCount = 0;
        this.withdrawnToday = 0.0;
    }

    // Deposit method
    public boolean deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

    // Withdrawal method
    public boolean withdraw(double amount, String pin) {

        // Check PIN
        if (!this.pin.equals(pin)) {
            return false;
        }

        // Check withdrawal amount
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        // Check available balance
        if (amount > balance) {
            return false;
        }

        // Check daily withdrawal limit
        if (amount > DAILY_LIMIT - withdrawnToday) {
            return false;
        }

        // Process withdrawal
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }
}