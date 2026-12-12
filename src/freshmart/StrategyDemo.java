package freshmart;

public class StrategyDemo {
    public static void main(String[] args) {
        PricingStrategySelector selector = new PricingStrategySelector();
        for (Category c : Category.values()) {
            PricingStrategy s = selector.getStrategy(c);
            System.out.println(c + " | fee " + s.getDeliveryFee()
                    + " | min " + s.getMinimumOrderValue()
                    + " | discount " + s.calculateDiscount(10000)
                    + " | tax " + s.calculateTax(10000));
        }
    }
}