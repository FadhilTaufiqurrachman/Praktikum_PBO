package Kuis1;

public class Peserta {
    private int idPeserta;
    private String nama, email;

    public Peserta(int idPeserta, String nama, String email) {
        this.idPeserta = idPeserta;
        this.nama = nama;
        this.email = email;
    }
    
    public int getIdPeserta() {
        return idPeserta;
    }
    public String getNama() {
        return nama;
    }
    public String getEmail() {
        return email;
    }

    public void daftarKursus(Kursus kursus) {
        System.out.println("Peserta Dengan Nama " + nama + " Telah Mendaftar Kursus " + kursus.getNamaKursus());
    }

    public void lihatKonten(Konten konten) {
        System.out.println(nama + " Sedang Melihat Konten: " + konten.getJudul());
        konten.tampilkanKonten();
    }
    
    public void bayar(Pembayaran pembayaran) {
        System.out.println(nama + " Melakukan Pembayaran.");
        pembayaran.prosesPembayaran();
    }
}