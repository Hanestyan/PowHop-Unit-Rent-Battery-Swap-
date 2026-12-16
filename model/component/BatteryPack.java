package evfleet.model.component;

public class BatteryPack {
    private String batteryId;
    private double capacityKwh;
    private double chargePercentage;
    private double healthPercentage;

    public BatteryPack(String batteryId, double capacityKwh, double chargePercentage) {
        this.batteryId = batteryId;
        this.capacityKwh = capacityKwh;
        this.chargePercentage = Math.max(0.0, Math.min(100.0, chargePercentage));
        this.healthPercentage = 100.0;
    }

    public double getAvailableKwh() {
        return (chargePercentage / 100.0) * capacityKwh;
    }

    public void consumeEnergy(double kwh) {
        double usedPercentage = (kwh / capacityKwh) * 100.0;
        this.chargePercentage = Math.max(0.0, this.chargePercentage - usedPercentage);
    }

    public void recharge(double kwh) {
        double addedPercentage = (kwh / capacityKwh) * 100.0;
        this.chargePercentage = Math.min(100.0, this.chargePercentage + addedPercentage);
    }

    public String getBatteryId() { return batteryId; }
    public double getCapacityKwh() { return capacityKwh; }
    public double getChargePercentage() { return chargePercentage; }
    public double getHealthPercentage() { return healthPercentage; }
}