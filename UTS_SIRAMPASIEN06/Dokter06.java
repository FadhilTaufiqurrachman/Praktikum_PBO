package UTS_SIRAMPASIEN06;

public class Dokter06 extends Orang06 {
    private int id;
    private String spesialis;
    
    public Dokter06(int id, String nama, boolean jenisKelamin, String alamat, String noTelp, String spesialis) {
        super(nama, jenisKelamin, alamat, noTelp);
        this.id = id;
        this.spesialis = spesialis;
    }

    public int getId() {
        return id;
    }
    public String getSpesialis() {
        return spesialis;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setSpesialis(String spesialis) {
        this.spesialis = spesialis;
    }

      @Override
    public void displayInfo() {
        System.out.println("========== Data Dokter ==========");
        System.out.println("ID Dokter       : " + id);
        super.displayInfo();
        System.out.println("Spesialisasi    : " + spesialis);
    }
}