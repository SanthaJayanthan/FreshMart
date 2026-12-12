package freshmart;

import java.util.ArrayList;

public class InvoiceGenerator {

    private PricingStrategySelector selector;

    public InvoiceGenerator(PricingStrategySelector selector) {
        this.selector = selector;
    }

    // make the invoice text of an order
    public String generateInvoice(Order order) {
        ArrayList<OrderItem> items = order.getItems();
        Customer c = order.getCustomer();

        // build the bill layer by layer
        BaseBill base = new BaseBill(items);
        DiscountDecorator discount = new DiscountDecorator(base, items, selector);
        DeliveryFeeDecorator delivery = new DeliveryFeeDecorator(discount, items, selector);
        TaxDecorator tax = new TaxDecorator(delivery, items, selector);

        String text = "========== FRESHMART INVOICE ==========\n";
        text += "Order ID: " + order.getOrderId() + "\n";
        text += "Delivery: " + order.getDeliveryDate() + ", " + order.getTimeSlot() + "\n";
        text += "Status: " + order.getStatus() + "\n\n";

        text += "Customer Details\n";
        text += "NIC: " + c.getNic() + "\n";
        text += "Name: " + c.getFullName() + "\n";
        text += "Contact: " + c.getContactNumber() + "\n";
        text += "Address: " + c.getDeliveryAddress() + "\n";
        text += "Email: " + c.getEmail() + "\n\n";

        text += "Products\n";
        for (OrderItem item : items) {
            Product p = item.getProduct();
            text += p.getProductId() + " | " + p.getName() + " | " + p.getCategory()
                    + " | Unit Price: " + String.format("%.2f", p.getUnitPrice())
                    + " | Qty: " + item.getQuantity() + "\n";
        }

        text += "\nProduct total: " + String.format("%.2f", base.getAmount()) + "\n";
        text += "Discount: " + String.format("%.2f", discount.getDiscount()) + "\n";
        text += "Delivery fee: " + String.format("%.2f", delivery.getDeliveryFee()) + "\n";
        text += "Tax: " + String.format("%.2f", tax.getTax()) + "\n";
        text += "Final payable amount: " + String.format("%.2f", tax.getAmount()) + "\n";
        text += "=======================================";
        return text;
    }
}