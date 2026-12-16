package evfleet.pattern.state;

import evfleet.model.vehicle.AbstractVehicle;
public class AvailableState implements VehicleState{
    @Override
    public void handleRent(AbstractVehicle vehicle){
        System.out.println("Kendaraan " + vehicle.getModel() + "sedang disewa");
        vehicle.setState(new InUseState());
    }
    @Override
    public void handleDrive(AbstractVehicle vehicle, double km){
        System.out.println("Kendaraan " + vehicle.getModel() + " belum disewa, tidak bisa dikendarai");
    }

    @Override
    public void handleReturn(AbstractVehicle vehicle){
        System.out.println("Kendaraan " + vehicle.getModel() + " sudah ada di pool");
    }
}
