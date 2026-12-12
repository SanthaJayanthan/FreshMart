package freshmart;

import java.util.ArrayList;

public class DiscountDecorator implements Bill {

    // order value must be more than this to get the discount
    public static final double DISCOUNT_LIMIT = 10000;

    private Bill bill;
    private ArrayList<OrderItem> items;
    private PricingStrategySelector selector;

    public DiscountDecorator(Bill bill, ArrayList<OrderItem> items, PricingStrategySelector selector) {
        this.bill = bill;
        this.items = items;
        this.selector = selector;
    }

    // discount amount, 0 if the order is not more than 10,000
    public double getDiscount() {
        if (bill.getAmount() <= DISCOUNT_LIMIT) {
            return 0;
        }
        double discount = 0;
        for (OrderItem item : items) {
            PricingStrategy s = selector.getStrategy(item.getProduct().getCategory());
            discount += s.calculateDiscount(item.getTotal());
        }
        return discount;
    }

    public double getAmount() {
        return bill.getAmount() - getDiscount();
    }
}