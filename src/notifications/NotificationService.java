package notifications;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    public static StatusCode send(Notification notification, Channel channel, User user) {
        if (!user.optIn(channel.getID())) {
            return StatusCode.OPT_OUT;
        }
        if (user.contactFor(channel) == null) {
            return StatusCode.NO_CONTACT;
        }

        try {
            channel.sendNotification(user.contactFor(channel), notification);
            return StatusCode.GOOD;
        }
        catch (DeliveryException deliveryException) {
            return StatusCode.REJECTED;
        }
    }

    public static List<StatusCode> sendAll(Notification notification, User user) {
        List<StatusCode> statusCodes = new ArrayList<>();
        for (Channel channel: user.getContacts().keySet()) {
            statusCodes.add(send(notification, channel, user));
        }
        return statusCodes;
    }

}
