package Jobsheet1;

public class KabelCharger {
    private int panjang;
    private String warna;

    public void setPanjang(int newValue) {
        panjang = newValue;
    }

    public void setWarna(String newValue) {
        warna = newValue;
    }

    public void menghubungkan() {
        System.out.println("Kabel Dengan Warna " + warna + " Sedang Terhubung Ke Perangkat");
    }

    public void mencabut() {
        System.out.println("Kabel Charger Dengan Warna " + warna + " Akan Dicabut");
    }

    public void cetakInformasi() {
        System.out.println("Object              : Kabel Charger");
        System.out.println("Panjang             : " + panjang + "CM");
        System.out.println("Warna               : " + warna);
    }
}