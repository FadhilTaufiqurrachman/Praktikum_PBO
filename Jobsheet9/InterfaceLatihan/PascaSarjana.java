package Jobsheet9.InterfaceLatihan;

public class PascaSarjana extends Mahasiswa implements ICumlaude, IBerprestasi {
    public PascaSarjana(String nama) {
        super(nama);
    }

    @Override
    public void lulus() {
        System.out.println("Aku Sudah Menyelesaikan Tesis.");
    }

    @Override
    public void meraihIPKTinggi() {
        System.out.println("IPK-Ku Lebih Dari 3,71.");
    }

    @Override
    public void menjuaraiKompetisi() {
        System.out.println("Saya Telah Menjuarai Kompetisi Internasional.");
    }

    @Override
    public void membuatPublikasiIlmiah() {
        System.out.println("Saya Menerbitkan Artikel Di Jurnal Internasional.");
    }
}