// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 4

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
    String address = getRecipient();

    // Rule 1: the address must exist and contain an @ sign
    if (address == null || !address.contains("@")) {
        return false;
    }

    // Rule 2: there must be a dot somewhere after the @ sign
    int atPosition = address.indexOf("@");
    String afterAt = address.substring(atPosition);
    if (!afterAt.contains(".")) {
        return false;
    }

    return true;
}

    @Override
    public double getCost() {
    return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}