// Name: Daniel Gyasi | Student ID: 22442417 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543", "Reminder: register your courses. ".repeat(6)));
        service.add(new SmsNotification("12345", "This should fail."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results have been released."));
        service.add(new PushNotification("tok_abc12345", "Library closes at 10pm today."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}