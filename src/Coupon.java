import java.math.BigDecimal;

public class Coupon {

    private final BigDecimal deficit;

    public Coupon(BigDecimal deficit) {
        this.deficit = deficit;
    }

    public BigDecimal getDeficit() {
        return deficit;
    }

}
