package latihan3;

public class Vehicle {
    // Properties
    protected String merk;
    protected String model;
    protected int tahunProduksi;
    protected String nomorPolisi;
    protected double hargaRentalPerHari;
    protected boolean tersedia;

    // Constructor
    public Vehicle(String merk, String model, int tahunProduksi,
                   String nomorPolisi, double hargaRentalPerHari) {
        // TODO: Implementasi
        this.merk = merk;
        this.model = model;
        this.tahunProduksi = tahunProduksi;
        this.nomorPolisi = nomorPolisi;
        this.hargaRentalPerHari = hargaRentalPerHari;
        this.tersedia = true;
    }

    // Method untuk rental
    public double hitungBiayaRental(int jumlahHari) {
        // TODO: Return harga rental * jumlah hari
        return this.hargaRentalPerHari * jumlahHari;
    }

    // Method displayInfo
    public void displayInfo() {
        // TODO: Display info vehicle
        System.out.println("Merk/Model : " + merk + " " + model);
        System.out.println("Tahun      : " + tahunProduksi);
        System.out.println("No. Polisi : " + nomorPolisi);
        System.out.println("Harga/hari : " + hargaRentalPerHari);
        System.out.println("Tersedia   : " + (tersedia ? "Ya" : "Tidak"));
    }

    // Getters and setters
    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}
