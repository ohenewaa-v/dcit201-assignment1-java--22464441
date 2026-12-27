// Name: BONSRA VANESSA OHENEWAA, Student ID: 22464441, Question 4
public class NotificationTest {
    public static void main(String[] args) {
                Notification n = new Notification("a", "b");
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are ready."));
        service.add(new PushNotification("tok_abc12345", "The library closes at 8pm."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0209876543", "Reminder. ".repeat(20))); // 200 characters

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-10 09:00");
    }
}
