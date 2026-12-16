package evfleet.pattern.state;

import evfleet.model.vehicle.AbstractVehicle;

public interface VehicleState{
    public void handleRent(AbstractVehicle vehicle);
    public void handleDrive(AbstractVehicle vehicle, double km);
    public void handleReturn(AbstractVehicle vehicle);  
}