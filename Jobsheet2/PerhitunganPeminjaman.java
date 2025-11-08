package Jobsheet2;

public class PerhitunganPeminjaman {
    int idPeminjaman;
    String namaMember, namaGame;
    double hargaBayar, hargaSewa;
    int lamaSewa;

    public PerhitunganPeminjaman(int idPeminjaman, String namaMember, String namaGame, double hargaSewa, int lamaSewa) {
        this.idPeminjaman = idPeminjaman;
        this.namaMember = namaMember;
        this.namaGame = namaGame;
        this.hargaSewa = hargaSewa;
        this.lamaSewa = lamaSewa;
    }

    public double hitungTotalBayar() {
        hargaBayar = hargaSewa * lamaSewa;
        return hargaBayar;
    }

    public void cetakHasilPeminjaman() {
        System.out.println("ID Peminjaman       : " + idPeminjaman);
        System.out.println("Nama Member         : " + namaMember);
        System.out.println("Nama Game           : " + namaGame);
        System.out.println("Lama Sewa (Hari)    : " + lamaSewa);
        System.out.println("Harga Sewa Per Hari : Rp." + hargaSewa);
        System.out.println("Total Bayar         : Rp." + hitungTotalBayar());
        System.out.println("---------------------------------------------------\n");
    }
}