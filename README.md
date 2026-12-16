Link Youtube : https://youtu.be/l_sjBtpw27
PowHop — Electric Vehicle Fleet & Battery Swap Management SystemPowHop adalah aplikasi manajemen armada kendaraan listrik (Electric Vehicle) dan stasiun penukaran baterai (Battery Swap Station) berbasis Java Object-Oriented Programming (OOP). Aplikasi ini memodelkan operasional penyewaan kendaraan listrik perkotaan dengan perhitungan tarif dinamis, simulasi konsumsi daya baterai secara real-time, mekanisme penukaran baterai instan otomatis, serta kalkulasi pengurangan emisi karbon ($\text{CO}_2$).🌍 Dukungan Sustainable Development Goals (SDGs)Proyek ini dirancang selaras dengan tujuan pembangunan berkelanjutan global:SDG 7 (Energi Bersih dan Terjangkau): Mengoptimalkan efisiensi penggunaan kendaraan listrik melalui sistem penukaran baterai instan (Swappable & SwapStation), mengatasi kendala waktu pengisian daya (charging time) yang lama.SDG 11 (Kota dan Permukiman yang Berkelanjutan): Mendukung ekosistem berbagi armada kendaraan listrik perkotaan (EV fleet sharing) guna mengurangi polusi udara dan ketergantungan pada kendaraan berbahan bakar fosil.SDG 13 (Penanganan Perubahan Iklim): Mengukur dan mencatat secara langsung penghematan emisi karbon ($\text{CO}_2$ dalam kg) pada setiap transaksi penyewaan berdasarkan jarak tempuh kendaraan.🏗️ Arsitektur & Penerapan Pilar OOPSistem dibangun secara modular menggunakan 13 Class dan 5 Interface yang menerapkan prinsip-prinsip dasar hingga lanjutan dalam rekayasa perangkat lunak berorientasi objek:Abstraction & Inheritance:AbstractVehicle berperan sebagai kelas induk abstrak yang mendefinisikan atribut umum armada (vehicleId, model, baseRatePerHour, odometerKm) serta kontrak metode abstrak calculateRange() dan calculateRentalCost(int hours).ElectricMotorbike dan ElectricCar mewarisi AbstractVehicle dan mengimplementasikan spesifikasi teknis masing-masing.Polymorphism (Dynamic Dispatch):FleetManager mengelola koleksi List<AbstractVehicle>. Pemanggilan calculateRange(), calculateRentalCost(), dan getTelemetryStatus() dieksekusi secara polimorfik saat runtime sesuai tipe objek aktualnya.Interface Segregation:Swappable: Kontrak khusus bagi kendaraan dengan baterai modular yang dapat ditukar (ElectricMotorbike).FastChargeable: Kontrak khusus bagi kendaraan dengan baterai tertanam berkapasitas besar (ElectricCar).Trackable: Kontrak telemetri jarak tempuh dan kalkulasi penghematan emisi karbon.Association, Aggregation, & Composition:Aggregation: AbstractVehicle memiliki BatteryPack. Objek baterai bersifat independen sehingga dapat dilepas dari motor dan dipindahkan ke SwapStation.Composition: AbstractVehicle mengelola List<MaintenanceLog> yang diinstansiasi langsung di dalam metode addMaintenanceLog(), sehingga siklus hidup riwayat servis terikat penuh pada objek kendaraan.Association: RentalTransaction terhubung dengan Customer dan AbstractVehicle untuk mencatat detail transaksi.Design Patterns:Strategy Pattern (PricingStrategy): Memisahkan algoritma perhitungan biaya sewa ke dalam kelas RegularPricing (tarif normal) dan MemberPricing (potongan diskon 20%) yang dipilih secara dinamis saat penyewaan.State Pattern (VehicleState): Mengelola perubahan status operasional kendaraan (AvailableState $\rightarrow$ InUseState $\rightarrow$ LowBatteryState) beserta validasi aksi di setiap status tanpa menumpuk percabangan kondisional.📂 Struktur Direktori & Daftar KelasPowHop/
├── src/
│   └── evfleet/
│       ├── MainApp.java                    # Antarmuka CLI & titik masuk utama aplikasi
│       ├── model/
│       │   ├── interfaces/
│       │   │   ├── Swappable.java          # Kontrak penukaran baterai modular
│       │   │   ├── FastChargeable.java     # Kontrak pengisian daya cepat
│       │   │   └── Trackable.java          # Kontrak telemetri & emisi CO2
│       │   ├── component/
│       │   │   ├── BatteryPack.java        # Entitas unit baterai & kapasitas kWh
│       │   │   ├── MaintenanceLog.java     # Catatan riwayat perawatan kendaraan
│       │   │   └── SwapStation.java        # Stasiun penukaran & pengisian baterai
│       │   ├── vehicle/
│       │   │   ├── AbstractVehicle.java    # Kelas induk abstrak armada EV
│       │   │   ├── ElectricMotorbike.java  # Subclass motor listrik (Swappable)
│       │   │   └── ElectricCar.java        # Subclass mobil listrik (FastChargeable)
│       │   └── transaction/
│       │       ├── Customer.java           # Data pelanggan, status member, & saldo
│       │       └── RentalTransaction.java  # Pencatatan transaksi & cetak struk
│       ├── pattern/
│       │   ├── strategy/
│       │   │   ├── PricingStrategy.java    # Interface Strategy Pattern tarif
│       │   │   ├── RegularPricing.java     # Implementasi tarif reguler
│       │   │   └── MemberPricing.java      # Implementasi tarif member (diskon)
│       │   └── state/
│       │       ├── VehicleState.java       # Interface State Pattern status unit
│       │       ├── AvailableState.java     # Status siap disewa
│       │       ├── InUseState.java         # Status sedang digunakan
│       │       └── LowBatteryState.java    # Status daya kritis (<= 20%)
│       └── service/
│           └── FleetManager.java           # Controller pusat operasional armada
└── README.md
🚀 Cara Menjalankan AplikasiPastikan Java Development Kit (JDK) versi 11 atau lebih baru sudah terpasang di sistem Anda.Buka terminal dan arahkan ke direktori utama proyek (PowHop/).Kompilasi seluruh kode sumber ke dalam folder bin:javac -d bin src/evfleet/*.java src/evfleet/model/interfaces/*.java src/evfleet/model/component/*.java src/evfleet/model/vehicle/*.java src/evfleet/model/transaction/*.java src/evfleet/pattern/strategy/*.java src/evfleet/pattern/state/*.java src/evfleet/service/*.java
(Atau pada sistem Linux/macOS/Git Bash dapat menggunakan perintah ringkas berikut):find src -name "*.java" > sources.txt && javac -d bin @sources.txt
Jalankan aplikasi:java -cp bin evfleet.MainApp
🖥️ Panduan Skenario DemonstrasiAplikasi menyediakan 5 menu utama pada antarmuka CLI untuk menguji seluruh alur bisnis sistem:Menu 1 — Laporan Status Armada & Riwayat Transaksi: Menampilkan kondisi terkini seluruh kendaraan (EV1 Vesmet Electric & EV2 BYD Seal), persentase baterai, estimasi jarak tempuh polimorfik, riwayat servis, dan log transaksi.Menu 2 — Sewa Kendaraan: Memproses penyewaan berdasarkan status pelanggan (Member otomatis mendapat diskon 20% via MemberPricing, Reguler menggunakan RegularPricing), memotong saldo pelanggan, mencetak struk estimasi penghematan $\text{CO}_2$, dan mengubah status unit menjadi InUseState.Menu 3 — Simulasi Perjalanan & Auto-Swap Baterai: Mensimulasikan jarak tempuh (misal: 70 km pada EV1). Ketika daya baterai turun di bawah 20%, kendaraan otomatis masuk ke LowBatteryState, diarahkan ke SwapStation untuk menukar baterai kosong dengan baterai penuh (100%), dan statusnya dipulihkan kembali menjadi AvailableState.Menu 4 — Tambah Catatan Servis: Menambahkan objek MaintenanceLog baru ke dalam kendaraan terpilih (Composition).Menu 0 — Keluar: Mengakhiri sesi simulasi aplikasi.👤 Informasi PengembangNama: Lugas Madya HanestyanProgram Studi: D4 Teknik Informatika — Politeknik Elektronika Negeri Surabaya (PENS)Mata Kuliah: Pemrograman Berorientasi Objek (PBO)
