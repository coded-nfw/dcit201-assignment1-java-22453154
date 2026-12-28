// Name: Nana Fosu Wiafe | Student ID: 22453154 | Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) return false;
        int atIndex = r.indexOf('@');
        return atIndex >= 0 && r.indexOf('.', atIndex + 1) > atIndex;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "[EMAIL] Scheduled for " + dateTime + " to " + getRecipient();
    }
}
