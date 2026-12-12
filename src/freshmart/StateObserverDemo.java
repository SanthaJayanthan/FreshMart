package freshmart;

import java.time.LocalDate;
import java.util.ArrayList;

public class StateObserverDemo {
    public static void main(String[] args) {
        Customer c = new Customer("200012345678", "Jay", "0771234567", "Colombo 05", "jay@mail.com");
        Product carrot = new Product("P001", "Carrot", Category.VEGETABLES, 250, 100, StockStatus.IN_STOCK);
        ArrayList<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(carrot, 8));
        LocalDate date = LocalDate.of(2026, 12, 20);

        // order 1: placed -> out for delivery -> delivered
        Order o1 = new Order(1, c, items, date, "9AM-12PM", new PlacedState());
        o1.addObserver(new CustomerNotifier(c));
        o1.notifyObservers();
        System.out.println("Deliver now: " + o1.deliver());
        o1.outForDelivery();
        System.out.println("Cancel: " + o1.cancel());
        o1.deliver();

        // order 2: placed -> cancelled
        Order o2 = new Order(2, c, items, date, "1PM-4PM", new PlacedState());
        o2.addObserver(new CustomerNotifier(c));
        o2.notifyObservers();
        o2.cancel();
        System.out.println("Out for delivery: " + o2.outForDelivery());
    }
}