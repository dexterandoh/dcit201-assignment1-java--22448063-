// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Question 4

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        if (recipient == null
                || recipient.length() > 254
                || !recipient.matches("^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@[A-Za-z0-9.-]+$")) {
            return false;
        }

        int atIndex = recipient.indexOf('@');
        if (atIndex != recipient.lastIndexOf('@')) {
            return false;
        }

        String localPart = recipient.substring(0, atIndex);
        String domain = recipient.substring(atIndex + 1);

        if (localPart.isEmpty()
                || localPart.length() > 64
                || localPart.startsWith(".")
                || localPart.endsWith(".")
                || localPart.contains("..")) {
            return false;
        }

        if (domain.isEmpty() || domain.startsWith(".") || domain.endsWith(".")
                || domain.contains("..")) {
            return false;
        }

        String[] labels = domain.split("\\.", -1);
        if (labels.length < 2) {
            return false;
        }

        for (String label : labels) {
            if (label.isEmpty()
                    || label.length() > 63
                    || label.startsWith("-")
                    || label.endsWith("-")) {
                return false;
            }
        }

        String topLevelDomain = labels[labels.length - 1];
        return topLevelDomain.matches("[A-Za-z]{2,}");
    }

    @Override
    public double getCost() {
        return 0.00;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
}