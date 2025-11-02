package latihan3;

public class Car extends Vehicle {
    // Properties tambahan
    private int jumlahPenumpang;
    private String tipeTransmisi; // "Manual", "Automatic"
    private boolean acTersedia;

    // Constructor
    public Car(String merk, String model, int tahunProduksi, String nomorPolisi,
               double hargaRentalPerHari, int jumlahPenumpang,
               String tipeTransmisi, boolean acTersedia) {
        // TODO: Implementasi dengan super
        super(merk, model, tahunProduksi, nomorPolisi, hargaRentalPerHari);
        this.jumlahPenumpang = jumlahPenumpang;
        this.tipeTransmisi = tipeTransmisi;
        this.acTersedia = acTersedia;
        this.tersedia = true;
    }

    // Override displayInfo
    @Override
    public void displayInfo() {
        // TODO: Call super dan tambah info Car
        super.displayInfo();
        System.out.println("Tipe Transmisi: " + tipeTransmisi);
        System.out.println("Jumlah Penumpang: " + jumlahPenumpang);
        System.out.println("AC: " + (acTersedia ? "Ada" : "Tidak"));
    }

    // Override biaya rental (Car bisa punya surcharge)
    @Override
    public double hitungBiayaRental(int jumlahHari) {
        // TODO: Implementasi dengan possible surcharge untuk AC
        double base = super.hitungBiayaRental(jumlahHari);
        double surchargePerDay = acTersedia ? 25000.0 : 0.0;
        return base + surchargePerDay * jumlahHari;
    }
}
