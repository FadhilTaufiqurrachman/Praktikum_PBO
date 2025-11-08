package Jobsheet9.InterfaceLatihan;

public class Sarjana extends Mahasiswa implements ICumlaude, IBerprestasi {
    public Sarjana(String nama) {
        super(nama);
    }

    @Override
    public void lulus() {
        System.out.println("Aku Sudah Menyelesaikan Skripsi.");
    }

    @Override
    public void meraihIPKTinggi() {
        System.out.println("IPK-Ku Lebih Dari 3,51.");
    }

    @Override
    public void menjuaraiKompetisi() {
        System.out.println("Saya Telah Menjuarai Kompetisi Nasional.");
    }

    @Override
    public void membuatPublikasiIlmiah() {
        System.out.println("Saya Menerbitkan Artikel Di Jurnal Nasional.");
    }
}