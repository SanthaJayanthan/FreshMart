package freshmart;

// anyone who wants to know when an order changes
public interface OrderObserver {
    void update(Order order);
}