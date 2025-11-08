package Jobsheet2;

public class TestBarangTugas {
    public static void main(String[] args) {
        System.out.println("========= Penjualan Barang =========");
        BarangTugas barang1 = new BarangTugas();
        barang1.kode = "B001";
        barang1.namaBarang = "Pensil";
        barang1.hargaDasar = 2000;
        barang1.diskon = 0.1f;
        barang1.tampilData();

        BarangTugas barang2 = new BarangTugas();
        barang2.kode = "B002";
        barang2.namaBarang = "Buku Tulis";
        barang2.hargaDasar = 5000;
        barang2.diskon = 0.2f;
        barang2.tampilData();
    }
}