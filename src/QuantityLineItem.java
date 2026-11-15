import java.math.BigDecimal;

public class QuantityLineItem implements LineItem {

    private final String name;
    private final BigDecimal cost;
    private final int quantity;

    public QuantityLineItem(String name, BigDecimal cost, int quantity) {
        this.name = name;
        this.cost = cost;
        this.quantity = quantity;
    }

    @Override
    public BigDecimal computeTotal() {
        return cost.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String receipt() {
        return "Product: " + getName() + ", Cost: " + cost + ", Total: " + computeTotal();
    }

    @Override
    public String getName() {
        return name;
    }

}
