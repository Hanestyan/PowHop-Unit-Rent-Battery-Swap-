package evfleet.model.vehicle;

import java.util.ArrayList;
import java.util.List;
import evfleet.model.component.BatteryPack;
import evfleet.model.component.MaintenanceLog;
import evfleet.model.interfaces.Trackable;
import evfleet.pattern.state.AvailableState;
import evfleet.pattern.state.VehicleState;

public abstract class AbstractVehicle implements Trackable {
    private String vehicleId;
    private String model;
    private double baseRatePerHour;
    private double odometerKm;
    private BatteryPack battery;
    private VehicleState currentState;
    private List<MaintenanceLog> maintenanceLogs;

    public AbstractVehicle(String vehicleId, String model, double baseRatePerHour, BatteryPack battery) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.baseRatePerHour = baseRatePerHour;
        this.odometerKm = 0.0;
        this.battery = battery;
        this.currentState = new AvailableState();
        this.maintenanceLogs = new ArrayList<>();
    }
                                                
    public abstract double calculateRange();
    public abstract double calculateRentalCost(int hours);

    public void rent() {
        currentState.handleRent(this);
    }

    public void drive(double distanceKm) {
        currentState.handleDrive(this, distanceKm);
    }

    public void returnVehicle() {
        currentState.handleReturn(this);
    }

    public void addMaintenanceLog(String description, double repairCost) {
        String logId = "LOG-" + (maintenanceLogs.size() + 1);
        maintenanceLogs.add(new MaintenanceLog(logId, description, repairCost));
    }

    @Override
    public double calculateCarbonSaved(double distanceKm) {
        return distanceKm * 0.12;
    }

    @Override
    public String getTelemetryStatus() {
        return String.format("[%s] %s | Odo: %.1f km | Baterai: %.1f%% | Est. Jarak: %.1f km",
                vehicleId, model, odometerKm, battery.getChargePercentage(), calculateRange());
    }

    public void addOdometer(double km) { this.odometerKm += km; }
    public String getVehicleId() { return vehicleId; }
    public String getModel() { return model; }
    public double getBaseRatePerHour() { return baseRatePerHour; }
    public double getOdometerKm() { return odometerKm; }
    public BatteryPack getBattery() { return battery; }
    public void setBattery(BatteryPack battery) { this.battery = battery; }
    public VehicleState getCurrentState() { return currentState; }
    public void setState(VehicleState state) { this.currentState = state; }
    public List<MaintenanceLog> getMaintenanceLogs() { return maintenanceLogs; }
}
