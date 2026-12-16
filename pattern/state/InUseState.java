package evfleet.pattern.state;

import evfleet.model.vehicle.AbstractVehicle;

public class InUseState implements VehicleState {
    @Override
    public void handleRent(AbstractVehicle vehicle) {
        System.out.println("[Warning] Unit sedang digunakan penyewa lain!");
    }

    @Override
    public void handleDrive(AbstractVehicle vehicle, double km) {
        double maxRange = vehicle.calculateRange();
        double kwhUsed = (maxRange > 0) ? (km / maxRange) * vehicle.getBattery().getAvailableKwh() : 0.0;
        vehicle.getBattery().consumeEnergy(kwhUsed);
        vehicle.addOdometer(km);

        System.out.printf("[Drive] %s menempuh %.1f km | Sisa Baterai: %.1f%%\n",
        vehicle.getModel(), km, vehicle.getBattery().getChargePercentage());

        if (vehicle.getBattery().getChargePercentage() <= 20.0) {
            System.out.println("[Alert] Baterai kritis (<= 20%) Status berubah menjadi LOW BATTERY.");
            vehicle.setState(new LowBatteryState());
        }
    }

    @Override
    public void handleReturn(AbstractVehicle vehicle) {
        System.out.println("[State] Unit " + vehicle.getModel() + " dikembalikan -> Status kembali AVAILABLE.");
        vehicle.setState(new AvailableState());
    }
}