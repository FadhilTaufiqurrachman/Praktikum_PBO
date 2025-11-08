package Jobsheet5.Percobaan4;

public class Penumpang {
    private String ktp;
    private String nama;
    
    public Penumpang(String ktp, String nama) {
        this.ktp = ktp;
        this.nama = nama;
    }

    public String getKtp() {
        return ktp;
    }
    public void setKtp(String ktp) {
        this.ktp = ktp;
    }

    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }

    public String info() {
        String info = "";
        info += "\tKTP    : " + this.ktp + "\n";
        info += "\t\tNama   : " + this.nama + "\n";
        return info;
    }
}