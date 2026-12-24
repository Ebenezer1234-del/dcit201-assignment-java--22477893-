// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 4
import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear UG students, the Sakai Orientation meeting has been moved to NNB3 of the NNB Block. "
                + "Please arrive by 10am and bring your Phones,laptops, and course registration forms with you. "
                + "Late arrivals will not be admitted to the hall, so plan your journey early.";

        service.add(new SmsNotification("0241234567", "Your exam timetable is now available on the DIGRADS portal."));
        service.add(new EmailNotification("student@ug.edu.gh", "Reminder: registration closes Friday at noon."));
        service.add(new PushNotification("tok_abc123xyz456", "Library hours change next week."));
        //Invalid recipient 
        service.add(new SmsNotification("0241234", "You are expected to report to the Hall by 3:00pm"));
        service.add(new SmsNotification("0501112222", longMessage));

        service.add(new EmailNotification("student@ug", "No dot after the @ sign."));
service.add(new PushNotification("tok_123", "Token is too short."));
service.add(new SmsNotification("0241234568", "a".repeat(160)));

       // Notification n = new Notification("0241234567", "test");
       // //Commented after trial.^^^^^^


        System.out.println("Long SMS length: " + longMessage.length());
        System.out.println();
        System.out.println("=== Sending ===");
        double total = service.sendAll();
        System.out.println(String.format(Locale.US, "Total cost: GHS %.2f", total));
        System.out.println();
        System.out.println("=== Scheduling ===");
        service.scheduleAll("2027-01-04 09:00");
    }
}