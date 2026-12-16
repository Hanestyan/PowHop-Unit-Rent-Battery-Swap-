package evfleet;

import java.util.Scanner;
import evfleet.model.component.BatteryPack;
import evfleet.model.component.MaintenanceLog;
import evfleet.model.component.SwapStation;
import evfleet.model.transaction.Customer;
import evfleet.model.transaction.RentalTransaction;
import evfleet.model.vehicle.AbstractVehicle;
import evfleet.model.vehicle.ElectricCar;
import evfleet.model.vehicle.ElectricMotorbike;
import evfleet.service.FleetManager;

public class MainApp {
    public static void main(String[] args) {
        FleetManager manager = new FleetManager();
        Scanner scanner = new Scanner(System.in);
        
        // Inisialisasi Data Awal Armada & Stasiun
        BatteryPack batMotor1 = new BatteryPack("BAT-M1", 2.5, 90.0);
        BatteryPack batCar1 = new BatteryPack("BAT-C1", 40.0, 85.0);
        BatteryPack batSpare = new BatteryPack("BAT-SPARE", 2.5, 100.0);

        AbstractVehicle motor1 = new ElectricMotorbike("EV1", "Vesmet electric", 15000.0, batMotor1);
        AbstractVehicle car1 = new ElectricCar("EV2", "BYD Seal", 60000.0, batCar1, 4);

        SwapStation station1 = new SwapStation("ST-01", "Keputih Surabaya");
        station1.addBatteryToSlot(batSpare);

        manager.registerVehicle(motor1);
        manager.registerVehicle(car1);
        manager.registerStation(station1);

        Customer memberUser = new Customer("CUST-01", "Lugas", true, 500000.0);
        Customer regUser = new Customer("CUST-02", "Hanestyan", false, 300000.0);

        int choice;
        do {
            System.out.println("\n=== POWHOP EV FLEET & SWAP SYSTEM ===");
            System.out.println("1. Lihat Laporan Status Armada");
            System.out.println("2. Sewa Kendaraan (Test Strategy Pattern)");
            System.out.println("3. Simulasi Perjalanan & Swap Baterai (Test State Pattern)");
            System.out.println("4. Tambah & Lihat Riwayat Servis (Test Composition)");
            System.out.println("5. Kembalikan Kendaraan ke Pool");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    manager.generateFleetReport();
                    break;
                case 2:
                    System.out.print("Pilih Penyewa (1 = Lugas [Member], 2 = Hanestyan [Reguler]): ");
                    int custOpt = scanner.nextInt();
                    scanner.nextLine();
                    Customer activeCust = (custOpt == 1) ? memberUser : regUser;

                    System.out.print("Masukkan ID Kendaraan (EV1 / EV2): ");
                    String rentId = scanner.nextLine();
                    System.out.print("Durasi sewa (jam): ");
                    int hrs = scanner.nextInt();

                    RentalTransaction tx = manager.rentVehicle(activeCust, rentId, hrs);
                    if (tx != null) tx.printReceipt();
                    break;
                case 3:
                    System.out.print("Masukkan ID Kendaraan (EV1 / EV2): ");
                    String tripId = scanner.nextLine();
                    System.out.print("Jarak tempuh simulasi (km): ");
                    double km = scanner.nextDouble();
                    manager.simulateTripAndSwap(tripId, km, station1);
                    break;
                case 4:
                    System.out.print("Masukkan ID Kendaraan (EV1 / EV2): ");
                    String logVehId = scanner.nextLine();
                    AbstractVehicle vLog = manager.findVehicleById(logVehId);
                    if (vLog != null) {
                        System.out.print("Deskripsi perbaikan: ");
                        String issue = scanner.nextLine();
                        System.out.print("Biaya perbaikan (Rp): ");
                        double cost = scanner.nextDouble();
                        vLog.addMaintenanceLog(issue, cost);
                        System.out.println("Riwayat Servis " + vLog.getModel() + ":");
                        for (MaintenanceLog log : vLog.getMaintenanceLogs()) {
                            System.out.println(" - " + log.getLogSummary());
                        }
                    }
                    break;
                case 5:
                    System.out.print("Masukkan ID Kendaraan yang dikembalikan: ");
                    String retId = scanner.nextLine();
                    AbstractVehicle vRet = manager.findVehicleById(retId);
                    if (vRet != null) vRet.returnVehicle();
                    break;
                case 0:
                    System.out.println("Sistem ditutup.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (choice != 0);

        scanner.close();
    }
}