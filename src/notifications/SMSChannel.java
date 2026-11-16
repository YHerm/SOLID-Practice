package notifications;

public class SMSChannel implements Channel {

    private static final int CHARACTERS_LIMIT = 160;

    @Override
    public String getID() {
        return "SMS";
    }

    @Override
    public void sendNotification(String address, Notification notification) {
        if (notification.length() > CHARACTERS_LIMIT) {
            throw new DeliveryException("To Long, Limit: " + CHARACTERS_LIMIT);
        }

        System.out.println("SMS to " + address + ": " + notification);
    }

}
