import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        Order order = new Order();

        order.addLineItem(new QuantityLineItem("Keyboard", new BigDecimal("49.90"), 1));
        order.addLineItem(new QuantityLineItem("USBCable", new BigDecimal("5.00"), 3));
        order.addLineItem(new QuantityLineItem("Mouse", new BigDecimal("25.00"), 2));
        order.addLineItem(new WeightLineItem("Apple", new BigDecimal("4.00"), new BigDecimal("0.75")));
        order.addLineItem(new BundleLineItem("Medal", 5, new BigDecimal("10")));

        order.addCoupon(new Coupon(BigDecimal.valueOf(-4)));
        order.addCoupon(new Coupon(BigDecimal.valueOf(-1)));

        order.printReceipt();
        order.mostExpensiveLineItem().ifPresent(lineItem -> System.out.println(lineItem.receipt()));
    }

}