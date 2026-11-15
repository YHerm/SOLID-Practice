package coupons;

import java.math.BigDecimal;

public class FlatCoupon implements ICoupon {

    private final BigDecimal discount;

    public FlatCoupon(BigDecimal discount) {
        this.discount = discount;
    }

    @Override
    public BigDecimal discount(BigDecimal totalBeforeCoupon) {
        return totalBeforeCoupon.add(discount);
    }

    @Override
    public String receipt() {
        return "Coupon Sum discount: " + discount;
    }

}
