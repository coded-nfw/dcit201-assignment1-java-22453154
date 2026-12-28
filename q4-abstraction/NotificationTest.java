// Name: Nana Fosu Wiafe | Student ID: 22453154 | Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMsg = "Dear students, this is a reminder that your DCIT 201 assignment is due soon. "
                + "Please ensure all four folders are tested, committed to GitHub, and zipped correctly before uploading to Sakai.";

        service.add(new SmsNotification("0241234567", "Class starts at 8:00 AM."));
        service.add(new SmsNotification("0551234567", longMsg));
        service.add(new EmailNotification("student@ug.edu.gh", "Your lab results have been posted."));
        service.add(new PushNotification("tok_abcdef123456", "New announcement in DCIT 201."));
        service.add(new EmailNotification("invalid-email", "This should fail."));

        System.out.println("--- Sending All ---");
        double total = service.sendAll();
        System.out.printf("Total Cost: GHS %.2f%n", total);

        System.out.println("\n--- Scheduling All ---");
        service.scheduleAll("2026-12-30 09:00");
    }
}
