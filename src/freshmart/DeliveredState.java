package freshmart;

public class DeliveredState implements OrderState {

    public String getName() { return "Delivered"; }

    // nothing can change after delivered
    public boolean outForDelivery(Order order) { return false; }
    public boolean deliver(Order order) { return false; }
    public boolean cancel(Order order) { return false; }
}