package freshmart;

// each status of an order is a state
public interface OrderState {
    String getName();
    boolean outForDelivery(Order order);
    boolean deliver(Order order);
    boolean cancel(Order order);
}