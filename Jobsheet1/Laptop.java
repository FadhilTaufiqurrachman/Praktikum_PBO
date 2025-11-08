package Jobsheet1;

public class Laptop {
    private String merek;
    private String graphicCard;

    public void setMerek(String newValue) {
        merek = newValue;
    }

    public void setBerat(String newValue) {
        graphicCard = newValue;
    }

    public void menyalakanLaptop() {
        System.out.println("Laptop " + merek + " Akan Dinyalakan");
    }

    public void membukaAplikasi() {
        System.out.println("Membuka Aplikasi Dengan GPU " + graphicCard);
    }
    
    public void cetakInformasi() {
        System.out.println("Object       : Laptop");
        System.out.println("Merek        : " + merek);
        System.out.println("Graphic Card : " + graphicCard);
    }
}