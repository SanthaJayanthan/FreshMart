package freshmart;

import java.time.LocalDate;
import java.util.ArrayList;

public class Order {

    private int orderId;
    private Customer customer;
    private ArrayList<OrderItem> items;
    private LocalDate deliveryDate;
    private String timeSlot;
    private OrderState state;

    // list of observers to notify
    private ArrayList<OrderObserver> observers = new ArrayList<>();

    public Order(int orderId, Customer customer, ArrayList<OrderItem> items,
                 LocalDate deliveryDate, String timeSlot, OrderState state) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.deliveryDate = deliveryDate;
        this.timeSlot = timeSlot;
        this.state = state;
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public ArrayList<OrderItem> getItems() { return items; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public String getTimeSlot() { return timeSlot; }
    public OrderState getState() { return state; }

    // change the state and tell the observers
    public void setState(OrderState state) {
        this.state = state;
        notifyObservers();
    }

    // current status name
    public String getStatus() { return state.getName(); }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    // tell all observers
    public void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(this);
        }
    }

    // the current state decides if the change is allowed
    public boolean outForDelivery() { return state.outForDelivery(this); }
    public boolean deliver() { return state.deliver(this); }
    public boolean cancel() { return state.cancel(this); }
}