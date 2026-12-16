package evfleet.model.interfaces;

import evfleet.model.component.BatteryPack;

public interface Swappable {
    BatteryPack swapBattery(BatteryPack newBattery);
}