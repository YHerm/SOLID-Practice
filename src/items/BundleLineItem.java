package items;

import java.math.BigDecimal;

public class BundleLineItem implements PhysicalItem {

    private final String name;
    private final int quantity;
    private final BigDecimal totalCost;
    private final BigDecimal weight;

    public BundleLineItem(String name,  int quantity, BigDecimal totalCost, BigDecimal weight) {
        this.name = name;
        this.quantity = quantity;
        this.totalCost = totalCost;
        this.weight = weight;
    }

    @Override
    public BigDecimal computeTotal() {
        return totalCost;
    }

    @Override
    public String receipt() {
        return quantity + " " + name + " for " + totalCost;
    }

    @Override
    public BigDecimal getTotalWeight() {
        return weight;
    }

}
