package freshmart;

import java.time.LocalDate;
import java.util.ArrayList;

public class OrderBuilder {

    private int orderId;
    private Customer customer;
    private ArrayList<OrderItem> items = new ArrayList<>();
    private LocalDate deliveryDate;
    private String timeSlot;
    private PricingStrategySelector selector;

    public OrderBuilder(int orderId, PricingStrategySelector selector) {
        this.orderId = orderId;
        this.selector = selector;
    }

    // each step returns the builder so the steps can be chained
    public OrderBuilder setCustomer(Customer customer) {
        this.customer = customer;
        return this;
    }

    public OrderBuilder addItem(Product product, int quantity) {
        items.add(new OrderItem(product, quantity));
        return this;
    }

    public OrderBuilder setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
        return this;
    }

    public OrderBuilder setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
        return this;
    }

    // check the order rules, then create the order
    public Order build() {
        if (customer == null) {
            throw new IllegalStateException("Customer is required");
        }
        if (items.isEmpty()) {
            throw new IllegalStateException("Order must have at least one product");
        }

        double total = 0;
        double minimum = 0;
        for (OrderItem item : items) {
            if (item.getQuantity() <= 0) {
                throw new IllegalStateException("Quantity must be at least 1");
            }
            if (item.getProduct().getStockStatus() != StockStatus.IN_STOCK) {
                throw new IllegalStateException("All products must be In Stock");
            }
            total += item.getTotal();
            // highest minimum order value of the categories in the order
            double m = selector.getStrategy(item.getProduct().getCategory()).getMinimumOrderValue();
            if (m > minimum) {
                minimum = m;
            }
        }

        if (deliveryDate == null) {
            throw new IllegalStateException("Delivery date is required");
        }
        if (timeSlot == null || timeSlot.trim().isEmpty()) {
            throw new IllegalStateException("Delivery time slot is required");
        }
        if (!deliveryDate.isAfter(LocalDate.now())) {
            throw new IllegalStateException("Delivery date must be after today (no same-day delivery)");
        }
        if (total < minimum) {
            throw new IllegalStateException("Order value is below the minimum order value");
        }

        // initial status is Placed
        return new Order(orderId, customer, items, deliveryDate, timeSlot, new PlacedState());
    }
}