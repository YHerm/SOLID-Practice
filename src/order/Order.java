package order;

import order.coupons.Coupon;
import order.items.Item;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Order {

    private final List<Item> items = new ArrayList<>();
    private final List<Coupon> coupons = new ArrayList<>();

    public Order() {}

    public void addLineItem(Item item) {
        items.add(item);
    }

    public void addCoupon(Coupon coupon) {
        coupons.add(coupon);
    }

    public Optional<Item> mostExpensiveLineItem() {
        if (items.isEmpty()) {
            return Optional.empty();
        }

        Item max = items.get(0);
        for (int i = 1; i < items.size(); i++) {
            Item current = items.get(i);
            if (max.computeTotal().compareTo(current.computeTotal()) < 0) {
                max = current;
            }
        }
        return Optional.of(max);
    }

    private BigDecimal computeDiscount(BigDecimal itemsTotal) {
        for (Coupon coupon : coupons) {
            itemsTotal = coupon.discountFor(itemsTotal);
        }
        return itemsTotal;
    }

    private BigDecimal computeItemsTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item item : items) {
            total = total.add(item.computeTotal());
        }
        return total;
    }

    private BigDecimal computeShipping() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item item : items) {
            total = total.add(item.computeShipping());
        }
        return total;
    }

    public BigDecimal computeTotal() {
        return computeDiscount(computeItemsTotal()).add(computeShipping());
    }

    public void printReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("Receipt:\n");
        receipt.append("-------------\n");

        for (Item item : items) {
            receipt.append(item.receipt()).append("\n");
        }
        receipt.append("-------------\n");

        for (Coupon coupon : coupons) {
            receipt.append(coupon.receipt()).append("\n");
        }
        receipt.append("-------------\n");

        receipt.append("Total no order.coupons: ").append(computeItemsTotal()).append("\n");
        receipt.append("Total shipping: ").append(computeShipping()).append("\n");
        receipt.append("-------------\n");

        receipt.append("Total: ").append(computeTotal()).append("\n");

        System.out.println(receipt);
    }

}
