package evfleet.service;

import java.util.ArrayList;
import java.util.List;
import evfleet.model.component.SwapStation;
import evfleet.model.interfaces.Swappable;
import evfleet.model.transaction.Customer;
import evfleet.model.transaction.RentalTransaction;
import evfleet.model.vehicle.AbstractVehicle;
import evfleet.pattern.state.AvailableState;
import evfleet.pattern.state.LowBatteryState;
import evfleet.pattern.strategy.MemberPricing;
import evfleet.pattern.strategy.PricingStrategy;
import evfleet.pattern.strategy.RegularPricing;

public class FleetManager {
    private List<AbstractVehicle> vehicles;
    private List<SwapStation> stations;
    private List<RentalTransaction> transactions;

    public FleetManager() {
        this.vehicles = new ArrayList<>();
        this.stations = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    public void registerVehicle(AbstractVehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void registerStation(SwapStation station) {
        stations.add(station);
    }

    // Helper internal untuk mencari kendaraan berdasarkan ID
    public AbstractVehicle findVehicleById(String vehicleId) {
        for (AbstractVehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(vehicleId)) {
                return v;
            }
        }
        return null;
    }

    // Alur Bisnis 1: Penyewaan Unit & Dynamic Pricing
    public RentalTransaction rentVehicle(Customer cust, String vehicleId, int hrs) {
        AbstractVehicle target = findVehicleById(vehicleId);

        if (target == null) {
            System.out.println("[Error] Kendaraan dengan ID " + vehicleId + " tidak ditemukan.");
            return null;
        }

        if (!(target.getCurrentState() instanceof AvailableState)) {
            System.out.println("[Info] Unit " + target.getModel() + " sedang tidak tersedia.");
            return null;
        }

        // Strategy Pattern: Pilih skema harga berdasarkan status member
        PricingStrategy strategy = cust.isMember() ? new MemberPricing(0.20) : new RegularPricing();
        String txId = "TX-" + (transactions.size() + 1);
        RentalTransaction tx = new RentalTransaction(txId, cust, target, hrs, strategy);

        // Cek & potong saldo pelanggan
        if (cust.deductBalance(tx.getTotalCost())) {
            target.rent(); // State berubah menjadi InUseState
            transactions.add(tx);
            System.out.println("[Sukses] Penyewaan berhasil untuk " + cust.getName());
            return tx;
        } else {
            System.out.println("[Gagal] Saldo " + cust.getName() + " tidak mencukupi.");
            return null;
        }
    }

    // Alur Bisnis 2: Simulasi Perjalanan & Battery Swap
    public void simulateTripAndSwap(String vehicleId, double km, SwapStation station) {
        AbstractVehicle target = findVehicleById(vehicleId);

        if (target == null) {
            System.out.println("[Error] Kendaraan tidak ditemukan.");
            return;
        }

        System.out.println("\n--- Simulasi Perjalanan: " + target.getModel() + " (" + km + " km) ---");
        target.drive(km);

        // Jika baterai kritis (LowBatteryState) dan unit mendukung swap
        if (target.getCurrentState() instanceof LowBatteryState) {
            if (target instanceof Swappable) {
                System.out.println("[Swap] Menuju stasiun " + station.getLocation() + " untuk tukar baterai...");
                boolean swapped = station.processBatterySwap((Swappable) target);
                if (swapped) {
                    target.setState(new AvailableState()); // Siap dipakai lagi setelah baterai penuh
                    System.out.println("[Sukses] Baterai berhasil ditukar! Daya sekarang: "
                            + target.getBattery().getChargePercentage() + "%");
                }
            } else {
                System.out.println("[Info] Unit ini tidak mendukung swap manual. Silakan gunakan Fast Charging.");
            }
        }
    }

    // Alur Bisnis 3: Laporan Armada (Membuktikan Polymorphism / Dynamic Dispatch)
    public void generateFleetReport() {
        System.out.println("\n================ LAPORAN STATUS ARMADA ================");
        for (AbstractVehicle v : vehicles) {
            // Dynamic dispatch: perilaku calculateRange() menyesuaikan tipe asli objek
            System.out.println(v.getTelemetryStatus() + " | Status: " + v.getCurrentState().getClass().getSimpleName());
        }
        System.out.println("Total Transaksi Tercatat: " + transactions.size());
        System.out.println("=======================================================");
    }

    // Getter untuk kebutuhan menu di MainApp
    public List<AbstractVehicle> getVehicles() { return vehicles; }
    public List<SwapStation> getStations() { return stations; }
}