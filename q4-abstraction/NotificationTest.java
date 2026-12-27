import java.util.Locale;

// Name: Dexter Kojo Andoh
// Student ID: 22448063
// Assignment: Q4 - Abstraction

public class NotificationTest {

    private static final String SCHEDULE_TIME = "2027-01-05 09:00";

    public static void main(String[] args) {
        SmsNotification sms160 = new SmsNotification("0412345678", "S".repeat(160));
        SmsNotification sms161 = new SmsNotification("0412345678", "L".repeat(161));
        SmsNotification invalidSms = new SmsNotification("12345", "Bad number");
        EmailNotification email = new EmailNotification("alice@example.com", "Welcome aboard!");
        EmailNotification invalidEmail = new EmailNotification("not-an-email", "This will fail");
        PushNotification push = new PushNotification("tok_abcdefgh1234", "New message waiting");
        PushNotification invalidPush = new PushNotification("tok_short", "Too short token");

        check(sms160.isValidRecipient(), "valid SMS recipient is accepted");
        check(!invalidSms.isValidRecipient(), "invalid SMS recipient is rejected");
        checkClose("160-character SMS costs one segment", sms160.getCost(), 0.05);
        checkClose("161-character SMS costs two segments", sms161.getCost(), 0.10);
        check(email.isValidRecipient(), "valid email recipient is accepted");
        check(!invalidEmail.isValidRecipient(), "invalid email recipient is rejected");
        check(push.isValidRecipient(), "valid push token is accepted");
        check(!invalidPush.isValidRecipient(), "short push token is rejected");
        check(sms160 instanceof Schedulable && email instanceof Schedulable,
                "SMS and email support scheduling");
        check(!(push instanceof Schedulable), "push notifications do not support scheduling");
        check(sms160.schedule(SCHEDULE_TIME).equals("SMS scheduled for " + SCHEDULE_TIME),
                "SMS scheduling message is returned");
        check(email.schedule(SCHEDULE_TIME).equals("Email scheduled for " + SCHEDULE_TIME),
                "email scheduling message is returned");
        check(sms161.send().contains("\"" + "L".repeat(30) + "...\""),
                "long message send output is shortened");
        check(invalidSms.send().startsWith("FAILED [SMS]"),
                "invalid notification is not sent");

        System.out.println("All notification tests passed.");

        NotificationService service = new NotificationService();
        service.add(sms160);
        service.add(sms161);
        service.add(invalidSms);
        service.add(email);
        service.add(invalidEmail);
        service.add(push);
        service.add(invalidPush);

        System.out.println("\n=== Sending ===");
        double totalCost = service.sendAll();
        checkClose("service totals only valid notification costs", totalCost, 0.15);
        System.out.printf(Locale.ROOT, "Total cost of valid notifications: $%.2f%n", totalCost);

        System.out.println("\n=== Scheduling ===");
        service.scheduleAll(SCHEDULE_TIME);
        System.out.println("Scheduling complete.");
    }

    private static void check(boolean passed, String description) {
        if (!passed) {
            throw new AssertionError(description);
        }
        System.out.println("PASS: " + description);
    }

    private static void checkClose(String description, double actual, double expected) {
        if (Math.abs(actual - expected) > 0.000001) {
            throw new AssertionError(description + ": expected " + expected + ", got " + actual);
        }
        System.out.println("PASS: " + description);
    }
}
