package freshmart;

public class VegetablesPricing implements PricingStrategy {

    public double getDeliveryFee() { return 300; }

    public double getMinimumOrderValue() { return 2000; }

    // 5% discount
    public double calculateDiscount(double amount) { return amount * 5 / 100; }

    // 5% tax
    public double calculateTax(double amount) { return amount * 5 / 100; }
}