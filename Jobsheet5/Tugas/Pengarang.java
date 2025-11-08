package Jobsheet5.Tugas;

public class Pengarang {
    private String nama, asal;
    private int tahunLahir;
    public Pengarang(String nama, String asal, int tahunLahir) {
        this.nama = nama;
        this.asal = asal;
        this.tahunLahir = tahunLahir;
    }

    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public String getAsal() {
        return asal;
    }
    public void setAsal(String asal) {
        this.asal = asal;
    }

    public int getTahunLahir() {
        return tahunLahir;
    }
    public void setTahunLahir(int tahunLahir) {
        this.tahunLahir = tahunLahir;
    }

    public String info() {
        return "Pengarang\t   : " + nama + "\nLahir\t\t   : " + tahunLahir + "\nAsal\t\t   : " + asal;
    }
}