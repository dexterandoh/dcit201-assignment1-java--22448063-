// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Assignment: Q4 - Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        System.out.println("Notification Test Running");
        service.add(new SmsNotification("0412345678", "Your appointment is confirmed for tomorrow at 9am."));
        service.add(new SmsNotification("12345", "Bad number"));
        service.add(new EmailNotification("alice@example.com", "Welcome aboard!"));
        service.add(new EmailNotification("not-an-email", "This will fail"));
        service.add(new PushNotification("tok_abcdefgh1234", "New message waiting"));
        service.add(new PushNotification("tok_short", "Too short token"));

        System.out.println("=== Sending ===");
        double total = service.sendAll();
        System.out.printf("Total cost of valid notifications: $%.2f%n", total);

        System.out.println("\n=== Scheduling ===");
        service.scheduleAll("2027-01-05 09:00");
        System.out.println("Scheduling complete.");
    }
}