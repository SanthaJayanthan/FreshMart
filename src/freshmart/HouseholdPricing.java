package freshmart;

public class HouseholdPricing implements PricingStrategy {

    public double getDeliveryFee() { return 500; }

    public double getMinimumOrderValue() { return 4000; }

    // 10% discount
    public double calculateDiscount(double amount) { return amount * 10 / 100; }

    // 10% tax
    public double calculateTax(double amount) { return amount * 10 / 100; }
}