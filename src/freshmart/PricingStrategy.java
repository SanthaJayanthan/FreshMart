package freshmart;

// pricing rules, each category has its own
public interface PricingStrategy {
    double getDeliveryFee();
    double getMinimumOrderValue();
    double calculateDiscount(double amount);
    double calculateTax(double amount);
}