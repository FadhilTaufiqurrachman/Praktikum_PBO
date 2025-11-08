package Jobsheet5.Tugas;

public class Anggota {
    private String idAnggota;
    private String nama;
    private Buku[] bukuDipinjam;
    private int jumlahBukuDipinjam;

    public Anggota(String idAnggota, String nama, int maxBuku) {
        this.idAnggota = idAnggota;
        this.nama = nama;
        this.bukuDipinjam = new Buku[maxBuku];
        this.jumlahBukuDipinjam = 0;
    }

    public String getIdAnggota() {
        return idAnggota;
    }

    public void setIdAnggota(String idAnggota) {
        this.idAnggota = idAnggota;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void pinjamBuku(Buku buku) {
        if (jumlahBukuDipinjam < bukuDipinjam.length) {
            bukuDipinjam[jumlahBukuDipinjam] = buku;
            jumlahBukuDipinjam++;
            System.out.println("Buku '" + buku.getJudul() + "' berhasil dipinjam oleh " + this.nama);
        } else {
            System.out.println("Maaf, jumlah buku yang dipinjam sudah mencapai batas.");
        }
    }
    
    public void infoBukuDipinjam() {
        System.out.println("\nBuku yang dipinjam oleh " + nama + ":");
        for (int i = 0; i < jumlahBukuDipinjam; i++) {
            System.out.println("- " + bukuDipinjam[i].getJudul());
        }
    }
}