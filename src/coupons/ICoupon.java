package coupons;

import java.math.BigDecimal;

public interface ICoupon {

    BigDecimal discount(BigDecimal totalBeforeCoupon);

    String receipt();

}
