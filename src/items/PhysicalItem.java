package items;

import java.math.BigDecimal;

public interface PhysicalItem extends LineItem {

    BigDecimal SHIPPING_FACTOR = new BigDecimal("1.5");

    BigDecimal getTotalWeight();

    @Override
    default BigDecimal computeShippingFee() {
        return getTotalWeight().multiply(SHIPPING_FACTOR);
    }

}
