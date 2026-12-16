package evfleet.pattern.state;
import evfleet.model.vehicle.AbstractVehicle;

public class LowBatteryState implements VehicleState{
	@Override
	public void handleRent(AbstractVehicle vehicle) {
        System.out.println("Baterai lemah, swap atau charge baterai dulu");
	}

	@Override
	public void handleDrive(AbstractVehicle vehicle, double km) {
        System.out.println("Daya tidak mencukupi");
	}

	@Override
	public void handleReturn(AbstractVehicle vehicle) {
        
	}
}