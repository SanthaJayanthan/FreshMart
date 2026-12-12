package freshmart;

import java.util.ArrayList;

public class InventoryManager {

    // list to keep all products
    private ArrayList<Product> products = new ArrayList<>();

    // add product, false if the id is already used
    public boolean addProduct(Product product) {
        if (findById(product.getProductId()) != null) {
            return false;
        }
        products.add(product);
        return true;
    }

    // find a product by id, null if not found
    public Product findById(String id) {
        for (Product p : products) {
            if (p.getProductId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    // update name, category and price
    public boolean updateProduct(String id, String name, Category category, double price) {
        Product p = findById(id);
        if (p == null) {
            return false;
        }
        p.setName(name);
        p.setCategory(category);
        p.setUnitPrice(price);
        return true;
    }

    // update stock quantity and status
    public boolean updateStock(String id, int quantity, StockStatus status) {
        Product p = findById(id);
        if (p == null) {
            return false;
        }
        p.setStockQuantity(quantity);
        p.setStockStatus(status);
        return true;
    }

    // remove a product
    public boolean removeProduct(String id) {
        Product p = findById(id);
        if (p == null) {
            return false;
        }
        products.remove(p);
        return true;
    }

    // get products of one category
    public ArrayList<Product> getProductsByCategory(Category category) {
        ArrayList<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory() == category) {
                result.add(p);
            }
        }
        return result;
    }
    
    // search by product id or name
    public ArrayList<Product> searchProducts(String keyword) {
        ArrayList<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getProductId().equalsIgnoreCase(keyword)
                    || p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    public ArrayList<Product> getAllProducts() {
        return products;
    }
}