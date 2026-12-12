package freshmart;

public class FruitsPricing implements PricingStrategy {

    public double getDeliveryFee() { return 350; }

    public double getMinimumOrderValue() { return 2500; }

    // 5% discount
    public double calculateDiscount(double amount) { return amount * 5 / 100; }

    // 5% tax
    public double calculateTax(double amount) { return amount * 5 / 100; }
}