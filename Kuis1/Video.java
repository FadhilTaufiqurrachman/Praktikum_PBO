package Kuis1;

public class Video extends Konten {
    private int durasi;
    
    public Video(String judul, int durasi) {
        super(judul, "Video");
        this.durasi = durasi;
    }
    
    public int getDurasi() {
        return durasi;
    }
    
    public void tampilkanVideo() {
        System.out.println("Menampilkan Video: " + getJudul() + " Dengan Durasi " + durasi + " Menit.");
    }
}
