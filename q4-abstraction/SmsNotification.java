// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Question 4

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int parts = Math.max(1, (getMessage().length() + 159) / 160);
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime;
    }
}