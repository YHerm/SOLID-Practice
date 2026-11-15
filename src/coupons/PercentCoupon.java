package coupons;

import java.math.BigDecimal;

public class PercentCoupon implements ICoupon {

    private final BigDecimal percent;

    public PercentCoupon(BigDecimal percent) {
        this.percent = percent;
    }

    @Override
    public BigDecimal discount(BigDecimal totalBeforeCoupon) {
        BigDecimal downCost = totalBeforeCoupon.multiply(percent.divide(new BigDecimal(100)));
        return totalBeforeCoupon.subtract(downCost);
    }

    @Override
    public String receipt() {
        return "Coupon Percent discount: " + percent + "%";
    }

}
