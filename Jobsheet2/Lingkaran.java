package Jobsheet2;

public class Lingkaran {
    public double phi = 3.14;
    public double r;

    public double hitungLuas() {
        return phi*r*r;
    }

    public double hitungKeliling() {
        return 2*phi*r;
    }

    public void tampilHasil() {
        System.out.println("Jari-Jari           : " + r);
        System.out.println("Luas Lingkaran      : " + hitungLuas());
        System.out.println("Keliling Lingkaran  : " + hitungKeliling() + "\n");
    }
}