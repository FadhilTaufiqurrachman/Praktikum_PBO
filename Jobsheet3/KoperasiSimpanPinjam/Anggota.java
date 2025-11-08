package Jobsheet3.KoperasiSimpanPinjam;

public class Anggota {
    private String nama;
    private int nomorKTP;
    private int limitPinjaman, jumlahPinjaman;

    public Anggota(String nama, int nomorKTP, int limitPinjaman) {
        this.nama = nama;
        this.nomorKTP = nomorKTP;
        this.limitPinjaman = limitPinjaman;
        this.jumlahPinjaman = 0;
    }

    public String getNama() {
        return nama;
    }

    public int getNomorKTP() {
        return nomorKTP;
    }

    public int getLimitPinjaman() {
        return limitPinjaman;
    }

    public int getJumlahPinjaman() {
        return jumlahPinjaman;
    }

    public void pinjam(int jumlah) {
        System.out.println("Meminjam Uang Sebesar : Rp." + jumlah + "...");
        if (jumlah <= limitPinjaman) {
            jumlahPinjaman += jumlah;
            System.out.println("Jumlah Pinjaman Saat Ini : Rp." + jumlahPinjaman + "\n");
        } else {
            System.out.println("Maaf, Jumlah Pinjaman Melebihi Limit. \n");
        }
    }

    public void angsur(int jumlah) {
        System.out.println("Membayar Angsuran Sebesar : Rp." + jumlah + "...");
        if (jumlah <= 0) {
            System.out.println("Jumlah Angsuran Harus Lebih Dari 0. \n");
            return;
        } else if (jumlah > jumlahPinjaman) {
            System.out.println("Jumlah Angsuran Melebihi Jumlah Pinjaman. \n");
            return;
        } 
        if (jumlah < (0.1 * jumlahPinjaman)) {
            System.out.println("Maaf, Angsuran Minimal Adalah 10% Dari Jumlah Pinjaman. \n");
        } else {
            jumlahPinjaman -= jumlah;
            if (jumlahPinjaman < 0) {
                jumlahPinjaman = 0;
            }
            System.out.println("Jumlah Pinjaman Saat Ini : Rp." + jumlahPinjaman + "\n");    
        }
    }
}