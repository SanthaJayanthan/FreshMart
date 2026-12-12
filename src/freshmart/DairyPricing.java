package freshmart;

public class DairyPricing implements PricingStrategy {

    public double getDeliveryFee() { return 400; }

    public double getMinimumOrderValue() { return 3000; }

    // 8% discount
    public double calculateDiscount(double amount) { return amount * 8 / 100; }

    // 8% tax
    public double calculateTax(double amount) { return amount * 8 / 100; }
}