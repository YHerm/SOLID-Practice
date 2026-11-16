package order.items;

import java.math.BigDecimal;

public interface DigitalItem extends Item {

    @Override
    default BigDecimal computeShipping() {
        return BigDecimal.ZERO;
    }

}
