import java.math.BigDecimal;

public class BundleLineItem implements LineItem{

    private final String name;
    private final int quantity;
    private final BigDecimal totalCost;

    public BundleLineItem(String name,  int quantity, BigDecimal totalCost) {
        this.name = name;
        this.quantity = quantity;
        this.totalCost = totalCost;
    }

    @Override
    public BigDecimal computeTotal() {
        return totalCost;
    }

    @Override
    public String receipt() {
        return quantity + " " + getName() + " for " + totalCost;
    }

    @Override
    public String getName() {
        return name;
    }

}
