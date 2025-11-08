package UTS_SIRAMPASIEN06;
import java.util.Date;

public class Pemeriksaan06 {
    private int id;
    private Date tanggalPemeriksaan;
    private String keluhan;
    private String diagnosa;
    private String tindakan;
    private String obat;
    private Dokter06 dokter;

    public Pemeriksaan06 (int id, Date tanggalPemeriksaan, String keluhan, String diagnosa, String tindakan, String obat, Dokter06 dokter) {
        this.id = id;
        this.tanggalPemeriksaan = tanggalPemeriksaan;
        this.keluhan = keluhan;
        this.diagnosa = diagnosa;
        this.tindakan = tindakan;
        this.obat = obat;
        this.dokter = dokter;
    }

    public int getId() {
        return id;
    }
    public Date getTanggalPemeriksaan() {
        return tanggalPemeriksaan;
    }
    public String getKeluhan() {
        return keluhan;
    }
    public String getDiagnosa() {
        return diagnosa;
    }
    public String getTindakan() {
        return tindakan;
    }
    public String getObat() {
        return obat;
    }
    public Dokter06 getDokter() {
        return dokter;
    }
}