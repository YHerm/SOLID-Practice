package notifications;


public class Main {

    public static void main(String[] args) {
        Notification notification = new Notification("Gamma", "Plssss let me pass");
        User user = new User("IDF");

        NotificationService.send(notification, new EmailChannel(), user);
    }

}
