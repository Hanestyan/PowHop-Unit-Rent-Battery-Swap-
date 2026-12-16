package evfleet.model.component;

import java.util.ArrayList;
import java.util.List;
import evfleet.model.interfaces.Swappable;

public class SwapStation {
    private String stationId;
    private String location;
    private List<BatteryPack> batterySlots;

    public SwapStation(String stationId, String location) {
        this.stationId = stationId;
        this.location = location;
        this.batterySlots = new ArrayList<>();
    }

    public void addBatteryToSlot(BatteryPack battery) {
        batterySlots.add(battery);
    }

    public boolean processBatterySwap(Swappable vehicle) {
        BatteryPack fullBattery = null;
        for (BatteryPack b : batterySlots) {
            if (b.getChargePercentage() >= 80.0) {
                fullBattery = b;
                break;
            }
        }

        if (fullBattery != null) {
            batterySlots.remove(fullBattery);
            BatteryPack oldBattery = vehicle.swapBattery(fullBattery);
            batterySlots.add(oldBattery);
            return true;
        }

        System.out.println("[Warning] Stok baterai penuh di " + location + " sedang kosong");
        return false;
    }

    public String getStationId() { return stationId; }
    public String getLocation() { return location; }
    public List<BatteryPack> getBatterySlots() { return batterySlots; }
}