package freshmart;

public class PlacedState implements OrderState {

    public String getName() { return "Placed"; }

    // placed order can go out for delivery
    public boolean outForDelivery(Order order) {
        order.setState(new OutForDeliveryState());
        return true;
    }

    // cannot deliver before it is out for delivery
    public boolean deliver(Order order) { return false; }

    // placed order can be cancelled
    public boolean cancel(Order order) {
        order.setState(new CancelledState());
        return true;
    }
}