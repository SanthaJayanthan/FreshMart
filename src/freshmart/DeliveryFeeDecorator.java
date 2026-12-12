package freshmart;

import java.util.ArrayList;

public class DeliveryFeeDecorator implements Bill {

    private Bill bill;
    private ArrayList<OrderItem> items;
    private PricingStrategySelector selector;

    public DeliveryFeeDecorator(Bill bill, ArrayList<OrderItem> items, PricingStrategySelector selector) {
        this.bill = bill;
        this.items = items;
        this.selector = selector;
    }

    // one delivery fee per order, the highest fee of the categories in the order
    public double getDeliveryFee() {
        double fee = 0;
        for (OrderItem item : items) {
            double f = selector.getStrategy(item.getProduct().getCategory()).getDeliveryFee();
            if (f > fee) {
                fee = f;
            }
        }
        return fee;
    }

    public double getAmount() {
        return bill.getAmount() + getDeliveryFee();
    }
}