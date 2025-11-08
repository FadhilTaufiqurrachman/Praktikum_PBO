package Kuis1;

public class Pembayaran {
    private int jumlah;
    private String metodePembayaran;
    
    public Pembayaran(int jumlah, String metodePembayaran) {
        this.jumlah = jumlah;
        this.metodePembayaran = metodePembayaran;
    }
    
    public void prosesPembayaran() {
        System.out.println("Pembayaran Sejumlah " + jumlah + " Diproses Dengan Metode " + metodePembayaran);
    }
}