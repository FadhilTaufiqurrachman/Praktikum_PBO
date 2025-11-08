package UTS_SIRAMPASIEN06;

public class Orang06 {
    private String nama;
    private boolean jenisKelamin;
    private String alamat;
    private String noTelp;

    public Orang06(String nama, boolean jenisKelamin, String alamat, String noTelp) {
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
        this.alamat = alamat;
        this.noTelp = noTelp;
    }
    public String getNama() {
        return nama;
    }
    public boolean isJenisKelamin() {
        return jenisKelamin;
    }
    public String getJenisKelaminString() {
        return jenisKelamin ? "Laki-laki" : "Perempuan";
    }
    public String getAlamat() {
        return alamat;
    }
    public String getNoTelp() {
        return noTelp;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
    public void setJenisKelamin(boolean jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
    public void setNoTelp(String noTelp) {
        this.noTelp = noTelp;
    }

    public void displayInfo() {
        System.out.println("Nama            : " + nama);
        System.out.println("Jenis Kelamin   : " + getJenisKelaminString());
        System.out.println("Alamat          : " + alamat);
        System.out.println("No. Telp        : " + noTelp);
    }
}