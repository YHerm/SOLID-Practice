package parkinglot;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private int capacity;
    private List<Ticket> tickets = new ArrayList<>();

    public ParkingLot(int capacity) {
        this.capacity = capacity;
    }

    public Ticket enter(int license) throws ParkingLotFull {
        if (tickets.size() == capacity) {
            throw new ParkingLotFull();
        }

        if (tickets.stream().anyMatch((ticket) -> ticket.getLicense() == license)) {
            throw new ParkingLotFull();
        }

        Ticket ticket = new Ticket(LocalTime.now().minusHours(1), license);
        tickets.add(ticket);
        return ticket;
    }

    public BigDecimal exit(Ticket ticket) throws UnknownTicket {
        boolean known = false;
        for (Ticket knowntTicket: tickets) {
            known |= knowntTicket.equals(ticket);
        }

        if (!known) {
            throw new UnknownTicket(ticket.getLicense());
        }

        return ticket.fee();
    }



}
