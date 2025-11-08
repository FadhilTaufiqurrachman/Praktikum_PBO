package Jobsheet2;

public class Barang {
    public String namaBrg, jenisBrg;
    public int stok;

    public void tampilBarang() {
        System.out.println("Nama Barang     : " + namaBrg);
        System.out.println("Jenis Barang    : " + jenisBrg);
        System.out.println("Stok            : " + stok + "\n");
    }

    public int tambahStok(int brgMasuk) {
        int stokBaru = brgMasuk + stok;
        return stokBaru;
    }
}