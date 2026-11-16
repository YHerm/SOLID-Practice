package parkinglot.fee;

import parkinglot.Ticket;

import java.math.BigDecimal;

public interface FeeCalculator {

    BigDecimal computeFee();

}
