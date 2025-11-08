package Jobsheet2;

public class BarangTugas {
    String kode, namaBarang;
    int hargaDasar;
    float diskon;

    public float hitungHargaJual() {
        float hargaJual = hargaDasar - (diskon * hargaDasar);
        return hargaJual;
    }

    public void tampilData() {
        System.out.println("Kode            : " + kode);
        System.out.println("Nama Barang     : " + namaBarang);
        System.out.println("Harga Dasar     : Rp." + hargaDasar);
        System.out.println("Diskon          : " + (diskon * 100) + "%");
        System.out.println("Harga Jual      : Rp." + hitungHargaJual());
        System.out.println("------------------------------------" + "\n");
    }
}