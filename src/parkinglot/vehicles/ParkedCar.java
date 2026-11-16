package parkinglot.vehicles;

import parkinglot.Ticket;
import parkinglot.fee.FeeCalculator;

import java.math.BigDecimal;

public class ParkedCar implements ParkedVehicle {

    private static final BigDecimal FEE_PER_HOUR = BigDecimal.valueOf(2);

    private String license;
    private Ticket ticket;
    private FeeCalculator feeCalculator;

    public ParkedCar(String license, Ticket ticket, FeeCalculator feeCalculator) {
        this.license = license;
        this.ticket = ticket;
        this.feeCalculator = feeCalculator;
    }

    @Override
    public String getLicense() {
        return license;
    }

    @Override
    public BigDecimal fee() {
        return feeCalculator.computeFee();
    }

}
