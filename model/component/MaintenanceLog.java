package evfleet.model.component;

import java.time.LocalDate;

public class MaintenanceLog {
    private String logId;
    private String date;
    private String description;
    private double repairCost;

    public MaintenanceLog(String logId, String description, double repairCost) {
        this.logId = logId;
        this.date = LocalDate.now().toString();
        this.description = description;
        this.repairCost = repairCost;
    }

    public String getLogSummary() {
        return String.format("[%s] %s - %s (Biaya: Rp%.0f)", logId, date, description, repairCost);
    }
}