package Kuis1;

public class Artikel extends Konten {
    private int jumlahKata;
    
    public Artikel(String judul, int jumlahKata) {
        super(judul, "Artikel");
        this.jumlahKata = jumlahKata;
    }
    
    public int getJumlahKata() {
        return jumlahKata;
    }
    
    public void tampilkanArtikel() {
        System.out.println("Menampilkan Artikel " + getJudul() + " Dengan Jumlah Kata " + jumlahKata + ".");
    }
    
}