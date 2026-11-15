package items;

import java.math.BigDecimal;

public interface DigitalItem extends LineItem {

    @Override
    default BigDecimal computeShippingFee() {
        return BigDecimal.ZERO;
    }

}
