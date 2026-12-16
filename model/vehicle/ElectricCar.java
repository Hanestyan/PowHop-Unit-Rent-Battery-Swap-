package evfleet.model.vehicle;

import evfleet.model.component.BatteryPack;
import evfleet.model.interfaces.FastChargeable;

public class ElectricCar extends AbstractVehicle implements FastChargeable {
    private int passengerCapacity;
    private double maxChargingKw;
    private double efficiencyKmPerKwh;

    public ElectricCar(String vehicleId, String model, double baseRatePerHour, BatteryPack battery, int passengerCapacity) {
        super(vehicleId, model, baseRatePerHour, battery);
        this.passengerCapacity = passengerCapacity;
        this.maxChargingKw = 50.0; // DC Fast Charging 50 kW
        this.efficiencyKmPerKwh = 6.5; // Efisiensi rata-rata mobil listrik: 6.5 km per kWh
    }

    @Override
    public double calculateRange() {
        return getBattery().getAvailableKwh() * efficiencyKmPerKwh;
    }

    @Override
    public double calculateRentalCost(int hours) {
        return (getBaseRatePerHour() * hours) + 25000.0;
    }

    @Override
    public double fastCharge(double kwhAdded) {
        getBattery().recharge(kwhAdded);
        return kwhAdded * 2500.0;
    }

    public int getPassengerCapacity() { return passengerCapacity; }
    public double getMaxChargingKw() { return maxChargingKw; }
}