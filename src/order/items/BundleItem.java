package order.items;

import java.math.BigDecimal;

public class BundleItem implements PhysicalItem {

    private final String name;
    private final int quantity;
    private final BigDecimal totalCost;
    private final BigDecimal weight;

    public BundleItem(String name,  int quantity, BigDecimal totalCost, BigDecimal weight) {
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
    public BigDecimal getTotalWeight() {
        return weight;
    }

    @Override
    public String receipt() {
        return "Product: Bundle! " + quantity + " " + name + " for " + totalCost;
    }

}
