package latihan3;

public class RentalTransaction {
    // Properties
    private String namaPelanggan;
    private Vehicle kendaraan;
    private int durasiHari;
    private double totalBiaya;

    // Constructor
    public RentalTransaction(String namaPelanggan, Vehicle kendaraan, int durasiHari) {
        // TODO: Implementasi
        // TODO: Calculate total biaya
        this.namaPelanggan = namaPelanggan;
        this.kendaraan = kendaraan;
        this.durasiHari = durasiHari;
        this.totalBiaya = kendaraan.hitungBiayaRental(durasiHari);
        kendaraan.setTersedia(false);
    }

    // Method display rental details
    public void displayRentalDetails() {
        // TODO: Print detail rental
        String jenis = kendaraan.getClass().getSimpleName(); // Car / Motorcycle / Vehicle
        System.out.println("Rental untuk: " + namaPelanggan);
        System.out.println("Kendaraan: " + kendaraan.merk + " " + kendaraan.model + " (" + jenis + ")");
        System.out.println("Durasi: " + durasiHari + " hari");
        System.out.println("Biaya per hari: " + kendaraan.hargaRentalPerHari);
        System.out.println("Total biaya: " + totalBiaya);
    }

    // Getters
    public double getTotalBiaya() {
        return totalBiaya;
    }

    public Vehicle getKendaraan() {
        return kendaraan;
    }
}
