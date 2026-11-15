package items;

import java.math.BigDecimal;

public class WeightLineItem implements PhysicalItem {

    private final String name;
    private final BigDecimal costForKg;
    private final BigDecimal kg;

    public WeightLineItem(String name, BigDecimal costForKg, BigDecimal kg) {
        this.name = name;
        this.costForKg = costForKg;
        this.kg = kg;
    }

    @Override
    public BigDecimal computeTotal() {
        return costForKg.multiply(kg);
    }

    @Override
    public String receipt() {
        return name + " " + kg + " @ " + costForKg + "/kg = " + computeTotal();
    }

    @Override
    public BigDecimal getTotalWeight() {
        return kg;
    }

}
