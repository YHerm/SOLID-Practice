package notifications;

public record Notification(String title, String body) {

    public int length() {
        return title.length() + body.length();
    }

    public String toString() {
        return "Title: " + title + ". Body: " + body;
    }

}
