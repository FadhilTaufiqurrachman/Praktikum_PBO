package Jobsheet5.Tugas;

public class Main {
    public static void main(String[] args) {
        Pengarang jkRowling = new Pengarang("J.K. Rowling", "Inggris", 1965);
        Penerbit bloomsbury = new Penerbit("Bloomsbury Publishing", "London");

        Buku harryPotter = new Buku("Harry Potter and the Sorcerer's Stone", 1997, 5, jkRowling, bloomsbury);

        Anggota andi = new Anggota("A001", "Andi Pratama", 3);

        System.out.println("Informasi Buku:");
        System.out.println(harryPotter.info());

        andi.pinjamBuku(harryPotter);

        Pengarang andreaHirata = new Pengarang("Andrea Hirata", "Indonesia", 1967);
        Penerbit bentangPustaka = new Penerbit("Bentang Pustaka", "Yogyakarta");
        Buku laskarPelangi = new Buku("Laskar Pelangi", 2005, 10, andreaHirata, bentangPustaka);
        
        andi.pinjamBuku(laskarPelangi);

        andi.infoBukuDipinjam();
    }
}