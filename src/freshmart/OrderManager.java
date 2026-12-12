package freshmart;

import java.util.ArrayList;

public class OrderManager {

    // list to keep all orders
    private ArrayList<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;
    private PricingStrategySelector selector;

    public OrderManager(PricingStrategySelector selector) {
        this.selector = selector;
    }

    // give a builder with the next order id
    public OrderBuilder newOrderBuilder() {
        return new OrderBuilder(nextOrderId, selector);
    }

    // save the order and notify the customer that it is placed
    public Order placeOrder(Order order) {
        orders.add(order);
        nextOrderId++;
        order.addObserver(new CustomerNotifier(order.getCustomer()));
        order.notifyObservers();
        return order;
    }

    // order history of one customer
    public ArrayList<Order> getOrdersByCustomer(String nic) {
        ArrayList<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getCustomer().getNic().equalsIgnoreCase(nic)) {
                result.add(o);
            }
        }
        return result;
    }

    // find an order by id, null if not found
    public Order findOrder(int orderId) {
        for (Order o : orders) {
            if (o.getOrderId() == orderId) {
                return o;
            }
        }
        return null;
    }

    // customer cancels own order, the state decides if it is allowed
    public boolean cancelOrder(int orderId, String nic) {
        Order o = findOrder(orderId);
        if (o == null) {
            return false;
        }
        if (!o.getCustomer().getNic().equalsIgnoreCase(nic)) {
            return false;
        }
        return o.cancel();
    }
}