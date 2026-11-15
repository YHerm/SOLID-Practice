import java.math.BigDecimal;

public class Coupon {

    private final BigDecimal discount;

    public Coupon(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

}
