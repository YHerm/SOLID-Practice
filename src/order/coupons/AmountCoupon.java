package order.coupons;

import java.math.BigDecimal;

public class AmountCoupon implements Coupon {

    private final BigDecimal amount;

    public AmountCoupon(BigDecimal amount) {
        this.amount = amount;
    }

    @Override
    public BigDecimal discountFor(BigDecimal total) {
        return total.add(amount);
    }

    @Override
    public String receipt() {
        return "Coupon amount discount: " + amount;
    }

}
