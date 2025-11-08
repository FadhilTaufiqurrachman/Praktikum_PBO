package Kuis1;

public class Instruktur {
    private String nama;
    private int idInstruktur;
    
    public Instruktur(String nama, int idInstruktur) {
        this.nama = nama;
        this.idInstruktur = idInstruktur;
    }

    public String getNama() {
        return nama;
    }
    public int getIdInstruktur() {
        return idInstruktur;
    }
    
    public void buatKonten(Konten konten) {
        System.out.println("(" + idInstruktur + ") " + nama + " Sedang Membuat Konten : " + konten.getJudul());
    }
}