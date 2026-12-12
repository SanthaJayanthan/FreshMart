package freshmart;

public class OrderItem {

    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    // unit price x quantity
    public double getTotal() {
        return product.getUnitPrice() * quantity;
    }
}