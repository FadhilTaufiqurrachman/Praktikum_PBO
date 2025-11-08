package Jobsheet1;

public class ObjectDemo {
    public static void main(String[] args) {
        KabelCharger kabelCharger = new KabelCharger();
        kabelCharger.setPanjang(100);
        kabelCharger.setWarna("Hitam");
        kabelCharger.cetakInformasi();
        kabelCharger.menghubungkan();
        kabelCharger.mencabut();
        System.out.println();

        KabelMicro kabelMicro = new KabelMicro();
        kabelMicro.setPanjang(120);
        kabelMicro.setWarna("Putih");
        kabelMicro.setMendukungOTG(true);
        kabelMicro.cetakInformasi();
        kabelMicro.menghubungkan();
        kabelMicro.menghubungkanDenganPerangkatOTG();
        System.out.println();

        KabelTypeC kabelTypeC = new KabelTypeC();
        kabelTypeC.setPanjang(150);
        kabelTypeC.setWarna("Merah");
        kabelTypeC.setKecepatanCharging("3");
        kabelTypeC.cetakInformasi();
        kabelTypeC.menghubungkan();
        kabelTypeC.mengisiDayaDenganCepat();
        System.out.println();

        Laptop laptop = new Laptop();
        laptop.setMerek("Asus ROG");
        laptop.setBerat("NVIDIA GeForce RTX 3060");
        laptop.cetakInformasi();
        laptop.menyalakanLaptop();
        laptop.membukaAplikasi();
        System.out.println();

        SmartWatch smartWatch = new SmartWatch();
        smartWatch.setMerek("Apple Watch");
        smartWatch.setBerat(300);
        smartWatch.cetakInformasi();
        smartWatch.menyalakan();
        smartWatch.menggunakan();
    }
}