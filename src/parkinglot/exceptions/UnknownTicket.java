package parkinglot.exceptions;

public class UnknownTicket extends RuntimeException {

    public UnknownTicket(String license) {
        super("Unknown ticket! License: " + license);
    }

}
