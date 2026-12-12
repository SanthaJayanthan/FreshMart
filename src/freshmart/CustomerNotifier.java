package freshmart;

public class CustomerNotifier implements OrderObserver {

    private Customer customer;

    public CustomerNotifier(Customer customer) {
        this.customer = customer;
    }

    // called when the order status changes
    public void update(Order order) {
        System.out.println("Notification to " + customer.getFullName() + " (" + customer.getEmail()
                + "): Order " + order.getOrderId() + " is now " + order.getStatus());
    }
}