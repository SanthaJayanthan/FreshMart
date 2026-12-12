package freshmart;

import java.util.HashMap;

public class PricingStrategySelector {

    // category and its pricing strategy
    private HashMap<Category, PricingStrategy> strategies = new HashMap<>();

    public PricingStrategySelector() {
        strategies.put(Category.VEGETABLES, new VegetablesPricing());
        strategies.put(Category.FRUITS, new FruitsPricing());
        strategies.put(Category.DAIRY, new DairyPricing());
        strategies.put(Category.HOUSEHOLD_ESSENTIALS, new HouseholdPricing());
    }

    // get the strategy for a category
    public PricingStrategy getStrategy(Category category) {
        return strategies.get(category);
    }
}