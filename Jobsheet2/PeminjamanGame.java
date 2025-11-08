package Jobsheet2;

public class PeminjamanGame {
    public static void main(String[] args) {
        System.out.println("=============== Persewaan Video Game ===============");
        PerhitunganPeminjaman peminjaman1 = new PerhitunganPeminjaman(1, "Alice", "The Legend of Zelda", 15000, 3);
        peminjaman1.cetakHasilPeminjaman();

        PerhitunganPeminjaman peminjaman2 = new PerhitunganPeminjaman(2, "Bob", "Super Mario Odyssey", 12000, 5);
        peminjaman2.cetakHasilPeminjaman();
    }
}