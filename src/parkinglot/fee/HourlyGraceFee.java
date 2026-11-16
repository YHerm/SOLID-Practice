package parkinglot.fee;

import java.math.BigDecimal;
import java.time.LocalTime;

public class HourlyGraceFee implements FeeCalculator {

    private LocalTime graceTime;
    private LocalTime startTime;
    private BigDecimal feePerHour;

    public HourlyGraceFee(LocalTime graceTime, LocalTime startTime, BigDecimal feePerHour) {
        this.graceTime = graceTime;
        this.startTime = startTime;
        this.feePerHour = feePerHour;
    }

    @Override
    public BigDecimal computeFee() {
        LocalTime timeIn = LocalTime.now().minusNanos(startTime.getNano());
        if (timeIn.isBefore(graceTime)) {
            return new BigDecimal(0);
        }
        return feePerHour.multiply(BigDecimal.valueOf(timeIn.getHour() + 1));
    }

}
