package Jobsheet7.Tugas.Overloading;

public class MainSegitiga {
    public static void main(String[] args) {
        Segitiga segitiga = new Segitiga();

        // Testing method totalSudut
        System.out.println("--- Testing Overloading totalSudut ---");
        System.out.println("Total Sudut Jika Diketahui Satu Sudut (90) : " + segitiga.totalSudut(90));
        System.out.println("Total Sudut Jika Diketahui Dua Sudut (60, 30) : " + segitiga.totalSudut(60, 30));
        System.out.println();

        // Testing method keliling
        System.out.println("--- Testing Overloading keliling ---");
        System.out.println("Keliling Jika Diketahui Tiga Sisi (10, 12, 15) : " + segitiga.keliling(10, 12, 15));
        System.out.println("Keliling Segitiga Siku-Siku Jika Diketahui Dua Sisi (10, 12) : " + segitiga.keliling(10, 12));
    }
}