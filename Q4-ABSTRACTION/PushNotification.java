// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 4

public class PushNotification extends Notification {
    
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push Notification";
    }

    @Override
    public boolean isValidRecipient() {
       String devicetoken = getRecipient();
       if(devicetoken==null||!devicetoken.startsWith("tok_")||devicetoken.length()<12){
        return false;
    }
    return true;
    }
    
    @Override
    public double getCost() {
        return 0.0;
    }
    
}
