package items;

import java.math.BigDecimal;

public class QuantityLineItem implements PhysicalItem {

    private final String name;
    private final BigDecimal cost;
    private final int quantity;
    private final BigDecimal weight;

    public QuantityLineItem(String name, BigDecimal cost, int quantity, BigDecimal weight) {
        this.name = name;
        this.cost = cost;
        this.quantity = quantity;
        this.weight = weight;
    }

    @Override
    public BigDecimal computeTotal() {
        return cost.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String receipt() {
        return "Product: " + name + ", Cost: " + cost + ", Quantity: " + quantity + ", Total: " + computeTotal();
    }

    @Override
    public BigDecimal getTotalWeight() {
        return weight.multiply(BigDecimal.valueOf(quantity));
    }

}
