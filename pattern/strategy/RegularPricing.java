package evfleet.pattern.strategy;

public class RegularPricing implements PricingStrategy{
    public double calculateFinalPrice(double baseCost, int hours){
        return baseCost;
    }
}