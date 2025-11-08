package Jobsheet5.Tugas;

public class Penerbit {
    private String namaPenerbit;
    private String kota;

    public Penerbit(String namaPenerbit, String kota) {
        this.namaPenerbit = namaPenerbit;
        this.kota = kota;
    }

    public String getNamaPenerbit() {
        return namaPenerbit;
    }
    public void setNamaPenerbit(String namaPenerbit) {
        this.namaPenerbit = namaPenerbit;
    }

    public String getKota() {
        return kota;
    }
    public void setKota(String kota) {
        this.kota = kota;
    }

    public String info() {
        return "Penerbit           : " + namaPenerbit + " (Kota : " + kota + ")";
    }
}