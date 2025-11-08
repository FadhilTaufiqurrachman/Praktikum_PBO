package Jobsheet1;

public class SmartWatch {
    private String merek;
    private int kapasitasBaterai;

        public void setMerek(String newValue) {
        merek = newValue;
    }

    public void setBerat(int newValue) {
        kapasitasBaterai = newValue;
    }

    public void menyalakan() {
        System.out.println("SmartWatch " + merek + " Akan Dinyalakan");
    }

    public void menggunakan() {
        System.out.println("SmartWatch Ini Memiliki Kapasitas Baterai " + kapasitasBaterai + "mAH Dapat Digunakan Sampai 6 Hari");
    }
    
    public void cetakInformasi() {
        System.out.println("Object            : SmartWatch");
        System.out.println("Merek             : " + merek);
        System.out.println("Kapasitas Baterai : " + kapasitasBaterai + "mAh");
    }
}