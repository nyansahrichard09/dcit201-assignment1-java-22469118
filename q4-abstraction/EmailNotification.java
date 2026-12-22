// Name: Nyansah Richard
// Student ID: 22469118
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        int atPosition = getRecipient().indexOf('@');

        return atPosition > 0
                && getRecipient().indexOf('.', atPosition) > atPosition + 1
                && getRecipient().indexOf('.', atPosition) < getRecipient().length() - 1;
    }

    @Override
    public double getCost() {
        return 0.00;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}