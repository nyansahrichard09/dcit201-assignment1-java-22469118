// Name: Nyansah Richard
// Student ID: 22469118
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        String longMessage = "A".repeat(170);

        service.add(new SmsNotification(
                "0241234567", longMessage));

        service.add(new EmailNotification(
                "richard@gmail.com", "Your registration was successful."));

        service.add(new PushNotification(
                "tok_123456789", "You have a new notification."));

        service.add(new EmailNotification(
                "invalid-email", "This notification has an invalid recipient."));

        service.add(new SmsNotification(
                "12345", "This is an invalid phone number."));

        System.out.println("NOTIFICATION RESULTS");
        System.out.println("==============================");

        double totalCost = service.sendAll();

        System.out.println("==============================");
        System.out.printf("Total Notification Cost: GHS %.2f%n", totalCost);

        System.out.println("\nSCHEDULED NOTIFICATIONS");
        System.out.println("==============================");

        service.scheduleAll("2026-12-23 10:00 AM");
    }
}