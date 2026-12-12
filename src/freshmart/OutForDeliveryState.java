package freshmart;

public class OutForDeliveryState implements OrderState {

    public String getName() { return "Out for Delivery"; }

    public boolean outForDelivery(Order order) { return false; }

    // out for delivery order can be delivered
    public boolean deliver(Order order) {
        order.setState(new DeliveredState());
        return true;
    }

    // cannot cancel after out for delivery
    public boolean cancel(Order order) { return false; }
}