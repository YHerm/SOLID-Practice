package order.items;

import java.math.BigDecimal;

public class WeightItem implements PhysicalItem {

    private final String name;
    private final BigDecimal pricePerKg;
    private final BigDecimal kg;

    public WeightItem(String name, BigDecimal pricePerKg, BigDecimal kg) {
        this.name = name;
        this.pricePerKg = pricePerKg;
        this.kg = kg;
    }

    @Override
    public BigDecimal computeTotal() {
        return pricePerKg.multiply(kg);
    }

    @Override
    public BigDecimal getTotalWeight() {
        return kg;
    }

    @Override
    public String receipt() {
        return "Product: " + name + " " + kg + " kg * " + pricePerKg + "/kg = " + computeTotal();
    }

}
