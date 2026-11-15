import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Order {

    private final List<LineItem> lineItems = new ArrayList<>();
    private final List<Coupon> coupons = new ArrayList<>();

    public Order() {}

    public void addLineItem(LineItem lineItem) {
        lineItems.add(lineItem);
    }

    public void addCoupon(Coupon coupon) {
        coupons.add(coupon);
    }

    private BigDecimal computeCoupons() {
        BigDecimal total = BigDecimal.ZERO;
        for (Coupon coupon : coupons) {
            total = total.add(coupon.getDiscount());
        }
        return total;
    }

    private BigDecimal computeLineItems() {
        BigDecimal total = BigDecimal.ZERO;
        for (LineItem lineItem : lineItems) {
            total = total.add(lineItem.computeTotal());
        }
        return total;
    }

    public Optional<LineItem> mostExpensiveLineItem() {
        if (lineItems.isEmpty()) {
            return Optional.empty();
        }

        LineItem max = lineItems.get(0);
        for (int i = 1; i < lineItems.size(); i++) {
            LineItem current = lineItems.get(i);
            if (max.computeTotal().compareTo(current.computeTotal()) < 0) {
                max = current;
            }
        }
        return Optional.of(max);
    }

    public BigDecimal computeTotal() {
        return computeLineItems().add(computeCoupons());
    }

    public void printReceipt() {
        StringBuilder receipt = new StringBuilder();
        for (LineItem lineItem : lineItems) {
            receipt.append(lineItem.receipt()).append("\n");
        }

        receipt.append("Total no coupons: ").append(computeLineItems()).append("\n");
        receipt.append("Total coupons: ").append(computeCoupons()).append("\n");
        receipt.append("Total: ").append(computeTotal());

        System.out.println(receipt);
    }

}
