package Jobsheet9.InterfaceLatihan;

public class Rektor {
    public void beriSertifikatCumlaude (ICumlaude mahasiswa) {
        System.out.println("Saya Rektor, Memberikan Sertifikat Cumlaude.");
        System.out.println("Selamat! Bagaimana Anda Bisa Cumlaude?");
        
        if (mahasiswa instanceof Mahasiswa) {
            ((Mahasiswa) mahasiswa).kuliahDiKampus();
        }

        mahasiswa.lulus();
        mahasiswa.meraihIPKTinggi();

        System.out.println("--------------------------------------------");   
    }

    public void beriSertifikatMawapres(IBerprestasi mahasiswa) {
        System.out.println("Saya Rektor, Memberikan Sertifikat Mawapres.");
        System.out.println("Selamat! Bagaimana Anda Bisa Berprestasi?");

        mahasiswa.menjuaraiKompetisi();
        mahasiswa.membuatPublikasiIlmiah();

        System.out.println("--------------------------------------------");   
    }
}