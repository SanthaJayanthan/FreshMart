package freshmart;

public class CancelledState implements OrderState {

    public String getName() { return "Cancelled"; }

    // nothing can change after cancelled
    public boolean outForDelivery(Order order) { return false; }
    public boolean deliver(Order order) { return false; }
    public boolean cancel(Order order) { return false; }
}