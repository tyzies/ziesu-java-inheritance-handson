package latihan3;

import java.text.NumberFormat;
import java.util.*;
import java.util.stream.Collectors;

public class VehicleManagementSystem {
    public static void main(String[] args) {
        /*
         * REAL-WORLD PROJECT: Vehicle Rental Management System
         *
         * Deskripsi: Sistem untuk mengelola rental kendaraan dengan berbagai
         * tipe kendaraan dan perhitungan biaya rental yang berbeda.
         */

        // ===== SETUP RENTAL SYSTEM =====
        System.out.println("=== VEHICLE RENTAL MANAGEMENT SYSTEM ===\n");

        // Latihan 1: Create vehicle fleet
        // - Buat 3 Mobil: Toyota Avanza, Honda Jazz, Suzuki Ertiga
        // - Buat 2 Motor: Honda Beat, Yamaha NMAX
        // - Set harga rental per hari untuk masing-masing
        Car avanza = new Car("Toyota", "Avanza", 2018, "B 1234 XYZ", 300_000.0, 7, "Manual", false); // Avanza tanpa surcharge AC
        Car jazz   = new Car("Honda", "Jazz",   2019, "B 5678 ABC", 320_000.0, 5, "Automatic", true);
        Car ertiga = new Car("Suzuki", "Ertiga",2017, "B 9999 QWE", 280_000.0, 7, "Manual", false);

        Motorcycle beat = new Motorcycle("Honda", "Beat", 2020, "D 1111 Z", 50_000.0, "Matic", 110);
        Motorcycle nmax = new Motorcycle("Yamaha", "NMAX", 2021, "D 2222 Y", 150_000.0, "Sport", 155);

        List<Vehicle> fleet = new ArrayList<>();
        fleet.add(avanza);
        fleet.add(jazz);
        fleet.add(ertiga);
        fleet.add(beat);
        fleet.add(nmax);

        System.out.println("Fleet created: " + fleet.size() + " vehicles\n");

        // Ekspektasi Output:
        // Fleet created: 5 vehicles

        // Latihan 2: Display all vehicles
        // - Loop semua kendaraan
        // - Display info lengkap masing-masing
        System.out.println("=== ALL VEHICLES ===");
        for (Vehicle v : fleet) {
            v.displayInfo();
            System.out.println();
        }

        // Ekspektasi Output:
        // [Info detail untuk setiap kendaraan]

        // Latihan 3: Rent a vehicle
        // - Customer "Andi" rental Toyota Avanza selama 3 hari
        // - Calculate total biaya
        // - Display rental details
        System.out.println("=== RENTAL: Andi ===");
        RentalTransaction rAndi = new RentalTransaction("Andi", avanza, 3);
        rAndi.displayRentalDetails();
        System.out.println();

        List<RentalTransaction> rentals = new ArrayList<>();
        rentals.add(rAndi);

        rentals.add(new RentalTransaction("Siti", jazz, 2));      // jazz 2 hari -> 640k (+ AC surcharge)
        rentals.add(new RentalTransaction("Budi", ertiga, 1));     // ertiga 1 hari -> 280k
        rentals.add(new RentalTransaction("Rina", ertiga, 3));  // ertiga 3 hari -> 840k
        rentals.add(new RentalTransaction("Putu", beat, 4));       // beat 4 hari -> discounted by Motorcycle.hitungBiayaRental logic
        rentals.add(new RentalTransaction("Sari", nmax, 3));
        rentals.add(new RentalTransaction("Galih", nmax, 2));

        // Ekspektasi Output:
        // Rental untuk: Andi
        // Kendaraan: Toyota Avanza (Mobil)
        // Durasi: 3 hari
        // Biaya per hari: Rp 300,000
        // Total biaya: Rp 900,000

        // Latihan 4: Calculate monthly revenue
        // - Rent beberapa kendaraan
        // - Calculate total revenue bulan ini
        double totalRevenue = rentals.stream().mapToDouble(RentalTransaction::getTotalBiaya).sum();
        System.out.println("Total revenue bulan ini: " + totalRevenue);
        System.out.println();

        // Ekspektasi Output:
        // Total revenue bulan ini: Rp 5,400,000

        // Latihan 5: Vehicle maintenance
        // - Mark beberapa kendaraan sebagai "under maintenance"
        // - Display available vehicles only
        avanza.setTersedia(false);
        nmax.setTersedia(false);

        long availableCount = fleet.stream().filter(Vehicle::isTersedia).count();
        long maintenanceCount = fleet.size() - availableCount;
        System.out.println("Available vehicles: " + availableCount);
        System.out.println("Under maintenance: " + maintenanceCount);
        System.out.println();

        // Ekspektasi Output:
        // Available vehicles: 3
        // Under maintenance: 2

        // Latihan 6: Find vehicles by criteria
        // - Find all Mobil dengan harga < Rp 350,000/hari
        // - Find all Motor jenis "matic"
        List<Car> cheapCars = fleet.stream()
                .filter(v -> v instanceof Car)
                .map(v -> (Car) v)
                .filter(c -> c.hargaRentalPerHari < 350_000.0)
                .collect(Collectors.toList());

        // - Find all Motor jenis "Matic"
        List<Motorcycle> maticMotors = fleet.stream()
                .filter(v -> v instanceof Motorcycle)
                .map(v -> (Motorcycle) v)
                .filter(m -> {
                    // access through reflection of field getter isn't needed; we implemented getJenis earlier as "jenisMotor"
                    // but to avoid changing class we assume Motorcycle has a getter getJenis() — if not, adapt accordingly.
                    try {
                        java.lang.reflect.Field f = m.getClass().getDeclaredField("jenisMotor");
                        f.setAccessible(true);
                        Object val = f.get(m);
                        return val != null && val.toString().equalsIgnoreCase("Matic");
                    } catch (Exception ex) {
                        // fallback: try method getJenis()
                        try {
                            Object val = m.getClass().getMethod("getJenis").invoke(m);
                            return val != null && val.toString().equalsIgnoreCase("Matic");
                        } catch (Exception ignored) {
                            return false;
                        }
                    }
                })
                .collect(Collectors.toList());

        System.out.println("Found " + cheapCars.size() + " Mobil sesuai kriteria (harga < Rp 350,000/hari)");
        System.out.println("Found " + maticMotors.size() + " Motor matic");
        System.out.println();

        // Ekspektasi Output:
        // Found 2 Mobil sesuai kriteria
        // Found 1 Motor matic

        // Latihan 7: Generate rental report
        // - Display summary rental bulan ini
        // - Group by vehicle type
        // - Show total revenue per type
        System.out.println("=== RENTAL REPORT ===");
        Map<String, Long> countByType = rentals.stream()
                .collect(Collectors.groupingBy(rt -> getVehicleTypeName(rt.getKendaraan()), Collectors.counting()));

        Map<String, Double> revenueByType = rentals.stream()
                .collect(Collectors.groupingBy(rt -> getVehicleTypeName(rt.getKendaraan()),
                        Collectors.summingDouble(RentalTransaction::getTotalBiaya)));

        // Print per type (ensure we print Mobil then Motor if present)
        if (countByType.containsKey("Mobil")) {
            System.out.println("Mobil: " + countByType.get("Mobil") + " rentals, " + formatRupiah(revenueByType.getOrDefault("Mobil", 0.0)));
        } else {
            System.out.println("Mobil: 0 rentals, Rp 0");
        }
        if (countByType.containsKey("Motor")) {
            System.out.println("Motor: " + countByType.get("Motor") + " rentals, " + formatRupiah(revenueByType.getOrDefault("Motor", 0.0)));
        } else {
            System.out.println("Motor: 0 rentals, Rp 0");
        }
        System.out.println("Total: " + formatRupiah(totalRevenue));
    }

    // Ekspektasi Output:
        // === RENTAL REPORT ===
        // Mobil: 15 rentals, Rp 4,200,000
        // Motor: 8 rentals, Rp 1,200,000
        // Total: Rp 5,400,000


        private static String getVehicleTypeName(Vehicle v) {
            if (v instanceof Car) return "Mobil";
            if (v instanceof Motorcycle) return "Motor";
            return "Vehicle";
        }

        // Simple rupiah formatting (uses grouping with commas, no decimals)
        private static String formatRupiah(double amount) {
            return "Rp " + String.format("%,.0f", amount);
        }
}
