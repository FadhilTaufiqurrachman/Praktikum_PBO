package Jobsheet7.Tugas.Overriding;

public class Mahasiswa extends Manusia {
    @Override
    public void makan() {
        System.out.println("Mahasiswa Makan Agar Fokus Saat Belajar.");
    }

    public void tidur() {
        System.out.println("Mahasiswa Butuh Tidur Yang Cukup.");
    }
}