package notifications;

public class EmailChannel implements Channel {

    @Override
    public String getID() {
        return "Email";
    }

    @Override
    public void sendNotification(String address, Notification notification) {
        System.out.println("EMAIL to " + address + ": " + notification);
    }

}
