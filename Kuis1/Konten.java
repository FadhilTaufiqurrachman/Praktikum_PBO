package Kuis1;

public class Konten {
    private String judul;
    protected String tipeKonten;
    
    public Konten(String judul, String tipeKonten) {
        this.judul = judul;
        this.tipeKonten = tipeKonten;
    }
    
    public String getJudul() {
        return judul;
    }
    public String getTipeKonten() {
        return tipeKonten;
    }
    
    public void tampilkanKonten() {
        System.out.println("Menampilkan Konten : " + tipeKonten);
    }
}