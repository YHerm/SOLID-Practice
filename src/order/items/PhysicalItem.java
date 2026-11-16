package order.items;

import java.math.BigDecimal;

public interface PhysicalItem extends Item {

    BigDecimal SHIPPING_FACTOR = new BigDecimal("1.5");

    BigDecimal getTotalWeight();

    @Override
    default BigDecimal computeShipping() {
        return getTotalWeight().multiply(SHIPPING_FACTOR);
    }

}
