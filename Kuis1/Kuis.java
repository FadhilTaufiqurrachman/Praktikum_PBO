package Kuis1;

public class Kuis extends Konten {
    private int waktuPengerjaan;

    public Kuis(String judul, int waktuPengerjaan) {
        super(judul, "Kuis");
        this.waktuPengerjaan = waktuPengerjaan;
    }

    public int getWaktuPengerjaan() {
        return waktuPengerjaan;
    }

    public void memulaiKuis() {
        System.out.println("Memulai Kuis " + getJudul() + " Dengan Waktu Pengerjaan " + waktuPengerjaan + " Menit.");
    }
}