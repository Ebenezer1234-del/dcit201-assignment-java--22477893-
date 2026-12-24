// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 4
public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null || r.length() != 10 || r.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < r.length(); i++) {
        char c = r.charAt(i);
        if (!Character.isDigit(c)) {
            return false;
        }
    }
        return true;
    }

    @Override
    public double getCost() {
        // GHS 0.05 for every 160 characters, or part of 160
        return Math.ceil(getMessage().length() / 160.0) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}