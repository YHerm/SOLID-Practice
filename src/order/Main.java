package order;

import order.coupons.PercentCoupon;
import order.coupons.AmountCoupon;
import order.items.BundleItem;
import order.items.QuantityItem;
import order.items.WeightItem;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        Order order = new Order();

        order.addLineItem(new QuantityItem("Keyboard", new BigDecimal("49.90"), 1, BigDecimal.valueOf(1)));
        order.addLineItem(new QuantityItem("USBCable", new BigDecimal("5.00"), 3, BigDecimal.valueOf(2)));
        order.addLineItem(new QuantityItem("Mouse", new BigDecimal("25.00"), 2, BigDecimal.valueOf(3)));
        order.addLineItem(new WeightItem("Apple", new BigDecimal("4.00"), new BigDecimal("0.75")));
        order.addLineItem(new BundleItem("Medal", 5, new BigDecimal("10"), BigDecimal.valueOf(4)));

        order.addCoupon(new AmountCoupon(BigDecimal.valueOf(-4)));
        order.addCoupon(new AmountCoupon(BigDecimal.valueOf(-1)));
        order.addCoupon(new PercentCoupon(BigDecimal.valueOf(10)));

        order.printReceipt();
        order.mostExpensiveLineItem().ifPresent(lineItem -> System.out.println(lineItem.receipt()));
    }

}