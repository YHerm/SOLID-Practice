package notifications;

public class PushChannel implements Channel {

    private static final int CHARACTERS_LIMIT = 120;

    @Override
    public String getID() {
        return "Push";
    }

    @Override
    public void sendNotification(String address, Notification notification) {
        if (notification.length() > CHARACTERS_LIMIT) {
            throw new DeliveryException("To Long, Limit: " + CHARACTERS_LIMIT);
        }

        System.out.println("Push to " + address + ": " + notification);
    }

}
