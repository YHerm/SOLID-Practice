package parkinglot;

import parkinglot.exceptions.AlreadyParked;
import parkinglot.exceptions.ParkingLotFull;
import parkinglot.exceptions.UnknownTicket;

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

    public Ticket enter(String license) throws ParkingLotFull {
        if (tickets.size() == capacity) {
            throw new ParkingLotFull();
        }

        if (tickets.stream().anyMatch((basicTicket) -> basicTicket.license().equals(license))) {
            throw new AlreadyParked();
        }

        Ticket newTicket = new Ticket(license, LocalTime.now());
        tickets.add(newTicket);
        return newTicket;
    }

    public BigDecimal exit(Ticket ticket) throws UnknownTicket {
        if (!tickets.contains(ticket)) {
            throw new UnknownTicket(ticket.license());
        }

        tickets.remove(ticket);
        return new BigDecimal(0);
    }



}
