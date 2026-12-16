package evfleet.model.vehicle;

import evfleet.model.component.BatteryPack;
import evfleet.model.interfaces.Swappable;

public class ElectricMotorbike extends AbstractVehicle implements Swappable{
    private double efficiencyKmPerKwh;

    public ElectricMotorbike(String vehicleId, String model, double baseRatePerHour, BatteryPack battery) {
        super(vehicleId, model, baseRatePerHour, battery);
        this.efficiencyKmPerKwh = 35.0; // Efisiensi rata-rata motor listrik: 35 km per kWh
    }

    @Override
    public double calculateRange() {
        return getBattery().getAvailableKwh() * efficiencyKmPerKwh;
    }

    @Override
    public double calculateRentalCost(int hours) {
        return getBaseRatePerHour() * hours;
    }

    @Override
    public BatteryPack swapBattery(BatteryPack newBattery) {
        BatteryPack oldBattery = getBattery();
        setBattery(newBattery);
        return oldBattery;
    }

}