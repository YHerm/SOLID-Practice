import coupons.ICoupon;
import items.LineItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Order {

    private final List<LineItem> lineItems = new ArrayList<>();
    private final List<ICoupon> coupons = new ArrayList<>();

    public Order() {}

    public void addLineItem(LineItem lineItem) {
        lineItems.add(lineItem);
    }

    public void addCoupon(ICoupon coupon) {
        coupons.add(coupon);
    }

    private BigDecimal computeCoupons(BigDecimal itemsTotal) {
        for (ICoupon coupon : coupons) {
            itemsTotal = coupon.discount(itemsTotal);
        }
        return itemsTotal;
    }

    private BigDecimal computeLineItems() {
        BigDecimal total = BigDecimal.ZERO;
        for (LineItem lineItem : lineItems) {
            total = total.add(lineItem.computeTotal());
        }
        return total;
    }

    private BigDecimal computeShipping() {
        BigDecimal total = BigDecimal.ZERO;
        for (LineItem lineItem : lineItems) {
            total = total.add(lineItem.computeShippingFee());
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
        return computeCoupons(computeLineItems()).add(computeShipping());
    }

    public void printReceipt() {
        StringBuilder receipt = new StringBuilder();
        for (LineItem lineItem : lineItems) {
            receipt.append(lineItem.receipt()).append("\n");
        }

        for (ICoupon coupon : coupons) {
            receipt.append(coupon.receipt()).append("\n");
        }

        receipt.append("Total no coupons: ").append(computeLineItems()).append("\n");
        receipt.append("Total shipping: ").append(computeShipping()).append("\n");
        receipt.append("Total: ").append(computeTotal()).append("\n");

        System.out.println(receipt);
    }

}
