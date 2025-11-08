package Jobsheet1;

public class KabelMicro extends KabelCharger {
    private boolean mendukungOTG;

    public void setMendukungOTG(boolean newValue) {
        mendukungOTG = newValue;
    }

    public void menghubungkanDenganPerangkatOTG() {
        if (mendukungOTG) {
            System.out.println("Kabel Micro USB Ini Mendukung Fitur OTG, Sedang Terhubung Dengan Perangkat OTG");
        } else {
            System.out.println("Kabel Micro USB Ini Tidak Mendukung Fitur OTG");
        }
    }

    public void cetakInformasi() {
        super.cetakInformasi();
        System.out.println("Merek               : Kabel Micro USB");
        System.out.println("Mendukung OTG       : " + (mendukungOTG ? "Ya" : "Tidak"));
    }
}