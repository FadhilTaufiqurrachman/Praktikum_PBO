package Jobsheet5.Percobaan4;

public class Gerbong {
    private String kode;
    private Kursi[] arrayKursi;
    
    private void initKursi() {
        for (int i = 0; i < arrayKursi.length; i++) {
            this.arrayKursi[i] = new Kursi(String.valueOf(i+1));
        }
    }

    public Gerbong(String kode, int jumlah) {
        this.kode = kode;
        this.arrayKursi = new Kursi[jumlah];
        this.initKursi();
    }

    public String info() {
        String info = "";
        info += "Kode        : " + kode + "\n";
        for (Kursi kursi : arrayKursi) {
            info += kursi.info();
        }
        return info;
    }

    public void setPenumpang(Penumpang penumpang, int nomor) {
        if (nomor >= 1 && nomor <= arrayKursi.length) {
            Kursi kursi = this.arrayKursi[nomor - 1];
            if (kursi.getPenumpang() == null) {
                kursi.setPenumpang(penumpang);
            } else {
                System.out.println("Kursi Sudah Terisi Oleh Penumpang Lain.");
            }
        } else {
            System.out.println("Nomor Kursi Tidak Valid.");
        }
    }
}