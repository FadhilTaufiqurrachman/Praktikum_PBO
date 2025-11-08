package Kuis1;

public class Kursus {
    private String namaKursus, deskripsi, kodeKursus;

    public Kursus(String namaKursus, String deskripsi, String kodeKursus) {
        this.namaKursus = namaKursus;
        this.deskripsi = deskripsi;
        this.kodeKursus = kodeKursus;
    }

    public String getNamaKursus() {
        return namaKursus;
    }
    public String getDeskripsi() {
        return deskripsi;
    }
    public String getKodeKursus() {
        return kodeKursus;
    }
    
    public void tambahKonten(Konten konten) {
        System.out.println("Konten " + konten.getJudul() + " Ditambahkan Ke Kursus " + namaKursus);
    }
    
    public void tambahInstruktur(Instruktur instruktur) {
        System.out.println("Instruktur " + instruktur.getNama() + " Ditambahkan Ke Kursus " + namaKursus);
    }
}