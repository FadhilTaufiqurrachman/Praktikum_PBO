package Jobsheet5.Tugas;

public class Buku {
    private String judul;
    private int tahunTerbit;
    private int jumlahSalinan;
    private Pengarang pengarang;
    private Penerbit penerbit;

    public Buku(String judul, int tahunTerbit, int jumlahSalinan, Pengarang pengarang, Penerbit penerbit) {
        this.judul = judul;
        this.tahunTerbit = tahunTerbit;
        this.jumlahSalinan = jumlahSalinan;
        this.pengarang = pengarang;
        this.penerbit = penerbit;
    }

    public String getJudul() {
        return judul;
    }
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }
    public void setTahunTerbit(int tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }

    public int getJumlahSalinan() {
        return jumlahSalinan;
    }
    public void setJumlahSalinan(int jumlahSalinan) {
        this.jumlahSalinan = jumlahSalinan;
    }

    public Pengarang getPengarang() {
        return pengarang;
    }
    public void setPengarang(Pengarang pengarang) {
        this.pengarang = pengarang;
    }

    public Penerbit getPenerbit() {
        return penerbit;
    }
    public void setPenerbit(Penerbit penerbit) {
        this.penerbit = penerbit;
    }

    public String info() {
        String info = "Judul              : " + judul + "\n";
        info += "Tahun Terbit       : " + tahunTerbit + "\n";
        info += "Salinan Tersedia   : " + jumlahSalinan + "\n";
        info += pengarang.info() + "\n";
        info += penerbit.info() + "\n";
        return info;
    }  
}