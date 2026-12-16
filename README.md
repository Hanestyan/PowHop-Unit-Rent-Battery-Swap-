# PowHop — Electric Vehicle Fleet & Battery Swap Management System

Aplikasi berbasis Java CLI yang menerapkan prinsip **Pemrograman Berorientasi Objek (OOP)** untuk memodelkan ekosistem penyewaan armada kendaraan listrik (*Electric Vehicle*) perkotaan yang terintegrasi dengan stasiun penukaran baterai (*Battery Swap Station*).

---
# Link Youtube : https://youtu.be/l_sjBtpw270
---

## Latar Belakang & Keselarasan SDGs

Pengembangan sistem **PowHop** mendukung transisi transportasi berkelanjutan dan selaras dengan agenda **Sustainable Development Goals (SDGs)**:

* **SDG 7 (Affordable and Clean Energy):** Mengatasi hambatan lamanya waktu pengisian daya kendaraan listrik roda dua melalui mekanisme penukaran baterai modular instan (`Swappable` & `SwapStation`).
* **SDG 11 (Sustainable Cities and Communities):** Mendukung skema berbagi armada kendaraan listrik perkotaan (*EV fleet sharing*) untuk mengurangi polusi udara dan emisi di wilayah urban.
* **SDG 13 (Climate Action):** Mengukur secara terkuantifikasi estimasi pengurangan emisi karbon ($\text{CO}_2$) pada setiap transaksi penyewaan melalui kontrak `Trackable`.

---

## Arsitektur OOP & Design Patterns

Proyek ini dibangun dengan **13 kelas dan 5 interface** yang menerapkan seluruh pilar OOP serta dua *behavioral design pattern*:

| Konsep OOP / Pattern | Implementasi di PowHop | Penjelasan Singkat |
| :--- | :--- | :--- |
| **Abstraction & Inheritance** | `AbstractVehicle` $\rightarrow$ `ElectricMotorbike`, `ElectricCar` | Kelas induk menyatukan atribut umum armada (`vehicleId`, `model`, `baseRatePerHour`, `battery`) dan mendeklarasikan kontrak abstrak `calculateRange()` serta `calculateRentalCost()`. |
| **Polymorphism (Dynamic Dispatch)** | `List<AbstractVehicle>` di `FleetManager` | Pemanggilan `calculateRange()` dan `calculateRentalCost()` mengeksekusi rumus efisiensi masing-masing *subclass* secara dinamis saat *runtime* (motor: `35.0` km/kWh, mobil: `6.5` km/kWh + asuransi). |
| **Interface Segregation** | `Swappable`, `FastChargeable`, `Trackable` | Memisahkan kapabilitas spesifik kendaraan: motor mendukung penukaran baterai (`Swappable`), sedangkan mobil mendukung pengisian cepat (`FastChargeable`). |
| **Aggregation** | `AbstractVehicle` $\diamond-$ `BatteryPack` & `SwapStation` | Objek baterai bersifat independen; saat dilepas dari motor, objek tetap eksis dan berpindah ke inventori stasiun swap. |
| **Composition** | `AbstractVehicle` $\blacklozenge-$ `MaintenanceLog` | Objek riwayat servis diinstansiasi langsung di dalam kendaraan melalui `addMaintenanceLog()` dan siklus hidupnya terikat pada kendaraan tersebut. |
| **Strategy Pattern** | `PricingStrategy` (`RegularPricing`, `MemberPricing`) | Menentukan rumus tarif penyewaan (tarif normal vs diskon 20% khusus pelanggan *Member*) secara dinamis saat transaksi dibuat. |
| **State Pattern** | `VehicleState` (`AvailableState`, `InUseState`, `LowBatteryState`) | Mengelola transisi status operasional dan perilaku kendaraan secara otomatis berdasarkan kondisi penggunaan dan kapasitas baterai ($\le 20\%$). |

---

## Struktur Direktori

```text
src/
└── evfleet/
    ├── MainApp.java
    ├── model/
    │   ├── component/
    │   │   ├── BatteryPack.java
    │   │   ├── MaintenanceLog.java
    │   │   └── SwapStation.java
    │   ├── interfaces/
    │   │   ├── FastChargeable.java
    │   │   ├── Swappable.java
    │   │   └── Trackable.java
    │   ├── transaction/
    │   │   ├── Customer.java
    │   │   └── RentalTransaction.java
    │   └── vehicle/
    │       ├── AbstractVehicle.java
    │       ├── ElectricCar.java
    │       └── ElectricMotorbike.java
    ├── pattern/
    │   ├── state/
    │   │   ├── AvailableState.java
    │   │   ├── InUseState.java
    │   │   ├── LowBatteryState.java
    │   │   └── VehicleState.java
    │   └── strategy/
    │       ├── MemberPricing.java
    │       ├── PricingStrategy.java
    │       └── RegularPricing.java
    └── service/
        └── FleetManager.java
