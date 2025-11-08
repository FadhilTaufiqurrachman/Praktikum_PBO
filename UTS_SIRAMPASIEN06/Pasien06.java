package UTS_SIRAMPASIEN06;

public class Pasien06 extends Orang06 {
    private int id;
    private RekamMedik06 rekamMedik;
    
    public Pasien06(int id, String nama, boolean jenisKelamin, String alamat, String noTelp) {
        super(nama, jenisKelamin, alamat, noTelp);
        this.id = id;
    }

    public Pasien06(int id, String nama, Boolean jenisKelamin, String alamat, String noTelp, RekamMedik06 rekamMedik) {
        super(nama, jenisKelamin, alamat, noTelp);
        this.id = id;
        this.rekamMedik = rekamMedik;
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }

    public void setRekamMedik(RekamMedik06 rekamMedik) {
        this.rekamMedik = rekamMedik;
    }
    public RekamMedik06 getRekamMedik() {
        return rekamMedik;
    }

    @Override
    public void displayInfo() {
        System.out.println("========== Data Pasien ==========");
        System.out.println("ID Pasien           : " + id);
        super.displayInfo(); 
    }
}