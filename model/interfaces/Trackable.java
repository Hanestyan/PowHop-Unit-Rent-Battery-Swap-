package evfleet.model.interfaces;

public interface Trackable {
    String getTelemetryStatus();
    double calculateCarbonSaved(double distanceKm);
}