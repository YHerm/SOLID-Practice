package notifications;

public interface Channel {

    String getID();

    void sendNotification(String address, Notification notification);

}
