package Jobsheet6.KendaraanOOP;

public class Truk extends Kendaraan {
    int kapasitasTon;

    public Truk(String merk, int tahunProduksi, int kapasitasTon) {
        super(merk, tahunProduksi);
        this.kapasitasTon = kapasitasTon;
    }

    @Override
    void jalankan() {
        System.out.println("Truk " + merk + " Berjalan...");
    }

    void info() {
        super.info();
        System.out.println("Kapasitas Ton   : " + kapasitasTon);
    }
}
