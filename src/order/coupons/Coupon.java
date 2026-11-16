package order.coupons;

import java.math.BigDecimal;

public interface Coupon {

    BigDecimal discountFor(BigDecimal total);

    String receipt();

}
