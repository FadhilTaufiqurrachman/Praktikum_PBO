package Jobsheet9.InterfaceLatihan;

public class Mahasiswa {
    protected String nama;

    public Mahasiswa(String nama) {
        this.nama = nama;
    }

    public void kuliahDiKampus() {
        System.out.println("Aku Mahasiswa, Namaku " + this.nama);
        System.out.println("Aku Berkuliah Di Kampus.");
    }
}