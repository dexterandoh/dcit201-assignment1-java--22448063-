import java.util.Locale;

// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Assignment: Q4 - Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message == null ? "" : message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED [" + getChannel() + "]: invalid recipient '" + recipient + "'";
        }
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format(Locale.ROOT, "Sent via %s to %s: \"%s\" (cost: $%.2f)",
                getChannel(), recipient, preview, getCost());
    }
}