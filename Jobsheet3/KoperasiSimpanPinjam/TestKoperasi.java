package Jobsheet3.KoperasiSimpanPinjam;
import java.util.Scanner;

public class TestKoperasi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Anggota donny = new Anggota("Donny", 111333444, 5000000);
        System.out.println("Nama Anggota    : " + donny.getNama());
        System.out.println("Limit Pinjaman  : Rp." + donny.getLimitPinjaman() + "\n");

        System.out.print("Masukkan Jumlah Uang Yang Ingin Dipinjam : ");
        int pinjamUang = input.nextInt();
        donny.pinjam(pinjamUang);

        System.out.print("Masukkan Jumlah Uang Yang Ingin Diangsur : ");
        int angsurUang = input.nextInt();
        donny.angsur(angsurUang);

        input.close();
    }
}