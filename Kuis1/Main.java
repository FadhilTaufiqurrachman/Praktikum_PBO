package Kuis1;

public class Main {
    public static void main(String[] args) {
        Peserta peserta1 = new Peserta(101, "Andi", "andi@email.com");
        Instruktur instruktur1 = new Instruktur("Budi", 201);
        Kursus kursus1 = new Kursus("Pemrograman Berorientasi Objek", "Belajar dasar-dasar PBO", "PBO-01");
        
        Konten video = new Video("Dasar-dasar Java", 45);
        Konten kuis = new Kuis("Kuis Bab 1", 30);
        Konten artikel = new Artikel("Sejarah PBO", 1200);

        System.out.println("-------------------- Proses Bisnis Edutech --------------------");
        
        instruktur1.buatKonten(video);
        instruktur1.buatKonten(kuis);
        instruktur1.buatKonten(artikel);
        System.out.println();
        
        kursus1.tambahKonten(video);
        kursus1.tambahKonten(kuis);
        kursus1.tambahKonten(artikel);
        System.out.println();

        peserta1.daftarKursus(kursus1);
        
        peserta1.lihatKonten(video);
        ((Video) video).tampilkanVideo();
        peserta1.lihatKonten(kuis);
        ((Kuis) kuis).memulaiKuis(); 
        peserta1.lihatKonten(artikel);
        ((Artikel) artikel).tampilkanArtikel();
        System.out.println();

        Pembayaran pembayaran1 = new Pembayaran(500000, "Kartu Kredit");
        peserta1.bayar(pembayaran1);
    }
}