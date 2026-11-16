package parkinglot;

public class UnknownTicket extends RuntimeException {

    public UnknownTicket(int license) {
        super("Unknown ticket! License: " + license);
    }

}
