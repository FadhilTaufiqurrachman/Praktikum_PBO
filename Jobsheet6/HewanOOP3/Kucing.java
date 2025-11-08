package Jobsheet6.HewanOOP3;

public class Kucing extends Mamalia{
    public Kucing(String nama, int umur) {
        super(nama, umur);
    }

    void berjalan() {
        System.out.println("Kucing Berjalan...");
    }
}