package freshmart;

public class Product {

    private String productId;
    private String name;
    private Category category;
    private double unitPrice;
    private int stockQuantity;
    private StockStatus stockStatus;

    public Product(String productId, String name, Category category,
                   double unitPrice, int stockQuantity, StockStatus stockStatus) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.stockStatus = stockStatus;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public Category getCategory() { return category; }
    public double getUnitPrice() { return unitPrice; }
    public int getStockQuantity() { return stockQuantity; }
    public StockStatus getStockStatus() { return stockStatus; }

    public void setName(String name) { this.name = name; }
    public void setCategory(Category category) { this.category = category; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
    public void setStockStatus(StockStatus stockStatus) { this.stockStatus = stockStatus; }

    // to print the product
    public String toString() {
        return productId + " | " + name + " | " + category + " | LKR " + unitPrice + " | " + stockStatus;
    }
}