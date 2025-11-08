package Jobsheet7.Tugas.Overriding;

public class Dosen extends Manusia {
    @Override
    public void makan() {
        System.out.println("Dosen Makan Untuk Menambah Energi Saat Mengajar.");
    }

    public void lembur() {
        System.out.println("Dosen Sering Lembur Untuk Menyelesaikan Pekerjaan.");
    }
}