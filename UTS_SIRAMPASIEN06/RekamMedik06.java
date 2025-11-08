package UTS_SIRAMPASIEN06;
import java.util.ArrayList;
import java.util.List;

public class RekamMedik06 {
    private int id;
    private Pasien06 pasien;
    private List<Pemeriksaan06> daftarPemeriksaan;

    public RekamMedik06(int id, Pasien06 pasien) {
        this.id = id;
        this.pasien = pasien;
        this.daftarPemeriksaan = new ArrayList<>();
    }

    public void tambahPemeriksaan(Pemeriksaan06 pemeriksaan) {
        if (daftarPemeriksaan == null) {
            daftarPemeriksaan = new ArrayList<>();
        }
        daftarPemeriksaan.add(pemeriksaan);
    }

    public void setDaftarPemeriksaan(List<Pemeriksaan06> daftarPemeriksaan) {
        this.daftarPemeriksaan = daftarPemeriksaan;
    }
    public List<Pemeriksaan06> getDaftarPemeriksaan() {
        return daftarPemeriksaan;
    }

    public int getId() {
        return id;
    }
    public Pasien06 getPasien() {
        return pasien;
    }
}