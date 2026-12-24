// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 4

import java.util.Locale;

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Each channel must say these three things for itself
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // The same steps for every channel; it cannot be overridden
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED | " + getChannel() + " | invalid recipient " + recipient;
        }

        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }

        return getChannel() + " | " + recipient + " | " + preview
                + " | Cost: GHS " + String.format(Locale.US, "%.2f", getCost());
    }
}