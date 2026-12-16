package evfleet.pattern.strategy;

public interface PricingStrategy {
   public double calculateFinalPrice(double baseCost, int hours);
}