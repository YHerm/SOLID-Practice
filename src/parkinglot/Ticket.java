package parkinglot;

import java.math.BigDecimal;
import java.time.LocalTime;

public class Ticket {

    private static final BigDecimal FEE_PER_HOUR = new BigDecimal("2.00");

    private LocalTime entryTime;
    private int license;

    public Ticket(LocalTime entryTime, int license) {
        this.entryTime = entryTime;
        this.license = license;
    }

    public int getLicense() {
        return license;
    }

    public BigDecimal fee() {
        return BigDecimal.valueOf(LocalTime.now().minusNanos(entryTime.toNanoOfDay()).getHour()).multiply(FEE_PER_HOUR);
    }

}
