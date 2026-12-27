// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Question 4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        if (n == null) {
            throw new IllegalArgumentException("Notification cannot be null.");
        }
        notifications.add(n);
    }

    public double sendAll() {

        double totalCost = 0.0;

        for (Notification n : notifications) {

            System.out.println(n.send());

            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {

        for (Notification n : notifications) {

            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}