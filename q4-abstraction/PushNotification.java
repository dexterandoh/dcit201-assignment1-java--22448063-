// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Question 4

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        return recipient != null
            && recipient.matches("tok_[A-Za-z0-9]{8,}");
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}