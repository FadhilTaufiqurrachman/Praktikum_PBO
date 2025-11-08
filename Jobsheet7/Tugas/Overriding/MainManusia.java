package Jobsheet7.Tugas.Overriding;

public class MainManusia {
    public static void main(String[] args) {
        System.out.println("----- Output Manusia -----");
        Manusia manusia1 = new Manusia();
        manusia1.bernafas();
        manusia1.makan();

        System.out.println("\n----- Output Dosen -----");
        Dosen dosen1 = new Dosen(); 
        dosen1.lembur();
        dosen1.makan();    

        System.out.println("\n----- Output Mahasiswa -----");
        Mahasiswa mahasiswa1 = new Mahasiswa();
        mahasiswa1.makan();
        mahasiswa1.tidur();
    }
}