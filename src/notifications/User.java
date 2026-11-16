package notifications;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class User {

    private final String name;
    private final Map<Channel, String> contacts = new HashMap<>();
    private final Set<String> optedIn = new HashSet<>();

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Map<Channel, String> getContacts() {
        return contacts;
    }

    public String contactFor(Channel channelID) {
        return contacts.get(channelID);
    }

    public boolean optIn(String channelID) {
        return optedIn.contains(channelID);
    }

}
