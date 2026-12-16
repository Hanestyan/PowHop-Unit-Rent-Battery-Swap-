package evfleet.pattern.strategy;

public class MemberPricing implements PricingStrategy{
    private double discountRate;

    public MemberPricing(double discountRate){
        this.discountRate = discountRate;
    }

    public double calculateFinalPrice(double baseCost, int hours){
        return baseCost - (baseCost * discountRate); 
    }
}