package order.coupons;

import java.math.BigDecimal;

public class PercentCoupon implements Coupon {

    private final BigDecimal percent;

    public PercentCoupon(BigDecimal percent) {
        this.percent = percent;
    }

    @Override
    public BigDecimal discountFor(BigDecimal total) {
        BigDecimal downCost = total.multiply(percent.divide(new BigDecimal(100)));
        return total.subtract(downCost);
    }

    @Override
    public String receipt() {
        return "Coupon Percent discount: " + percent + "%";
    }

}
