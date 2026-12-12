package freshmart;

import java.util.ArrayList;

public class BaseBill implements Bill {

    private ArrayList<OrderItem> items;

    public BaseBill(ArrayList<OrderItem> items) {
        this.items = items;
    }

    // sum of unit price x quantity
    public double getAmount() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getTotal();
        }
        return total;
    }
}