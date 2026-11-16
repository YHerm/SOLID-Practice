package parkinglot.vehicles;

import parkinglot.Ticket;

import java.math.BigDecimal;

public class ParkedMotorcycle implements ParkedVehicle {

    private static final BigDecimal FEE_PER_HOUR = BigDecimal.valueOf(1);

    private String license;
    private Ticket ticket;

    public ParkedMotorcycle(String license, Ticket ticket) {
        this.license = license;
        this.ticket = ticket;
    }

    @Override
    public String getLicense() {
        return license;
    }

    @Override
    public BigDecimal fee() {
        if (ticket.localTime().getMinute() <= 15) {
            return new BigDecimal(0);
        }
        return FEE_PER_HOUR.multiply(BigDecimal.valueOf(ticket.localTime().getHour()));
    }

}
