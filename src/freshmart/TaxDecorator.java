package freshmart;

import java.util.ArrayList;

public class TaxDecorator implements Bill {

    private Bill bill;
    private ArrayList<OrderItem> items;
    private PricingStrategySelector selector;

    public TaxDecorator(Bill bill, ArrayList<OrderItem> items, PricingStrategySelector selector) {
        this.bill = bill;
        this.items = items;
        this.selector = selector;
    }

    // tax of each category on its value after discount
    public double getTax() {
        double productTotal = 0;
        for (OrderItem item : items) {
            productTotal += item.getTotal();
        }
        boolean discounted = productTotal > DiscountDecorator.DISCOUNT_LIMIT;

        double tax = 0;
        for (OrderItem item : items) {
            PricingStrategy s = selector.getStrategy(item.getProduct().getCategory());
            double value = item.getTotal();
            if (discounted) {
                value = value - s.calculateDiscount(value);
            }
            tax += s.calculateTax(value);
        }
        return tax;
    }

    public double getAmount() {
        return bill.getAmount() + getTax();
    }
}