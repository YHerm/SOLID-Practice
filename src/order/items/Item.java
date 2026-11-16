package order.items;

import java.math.BigDecimal;

public interface Item {

    BigDecimal computeTotal();

    BigDecimal computeShipping();

    String receipt();

}