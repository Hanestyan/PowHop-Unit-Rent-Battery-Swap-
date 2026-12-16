package evfleet.model.transaction;
import evfleet.model.vehicle.AbstractVehicle;
import evfleet.pattern.strategy.PricingStrategy;

public class RentalTransaction{
    private String transactionId;
    private Customer customer;
    private AbstractVehicle vehicle;
    private int durationHours;
    private double totalCost;
    private double carbonSavedKg;

    public RentalTransaction(String txId, Customer cust, AbstractVehicle vehicle, int hrs, PricingStrategy strategy){
        this.transactionId = txId;
        this.customer = cust;
        this.vehicle = vehicle;
        this.durationHours = hrs;
        double baseCost = vehicle.calculateRentalCost(hrs);
        this.totalCost = strategy.calculateFinalPrice(baseCost, hrs);
        this.carbonSavedKg = vehicle.calculateCarbonSaved(hrs * 15.0);
    }

    public double getTotalCost() { return totalCost; }

    public void printReceipt() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Customer      : " + customer.getName());
        System.out.println("Vehicle       : " + vehicle.getModel());
        System.out.println("Duration      : " + durationHours + " hours");
        System.out.printf("Total Cost    : Rp%.0f\n", totalCost);
        System.out.printf("Carbon Saved  : %.2f kg CO2\n", carbonSavedKg);
    }
}