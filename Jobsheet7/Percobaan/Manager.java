package Jobsheet7.Percobaan;

public class Manager extends Karyawan {
    private double tunjangan;
    private String bagian;
    private Staff st[];

    public void setTunjangan(double tunjangan) {
        this.tunjangan = tunjangan;
    }
    public double getTunjangan() {
        return tunjangan;
    }
    public void setBagian(String bagian) {
        this.bagian = bagian;
    }
    public String getBagian() {
        return bagian;
    }
    public void setStaff(Staff st[]) {
        this.st = st;
    }
    public void viewStaff() {
        int i;
        System.out.println("========== Data Staff ==========");
        for (i = 0; i < st.length; i++) {
            st[i].lihatInfo();
        }
        System.out.println("================================");
    }

    public void lihatInfo() {
        System.out.println("========= Data Manager =========");
        System.out.println("NIP           : " + this.getNip());
        System.out.println("Nama          : " + this.getNama());
        System.out.println("Golongan      : " + this.getGolongan());
        System.out.printf("Tunjangan     : %.0f\n", this.getTunjangan());
        System.out.printf("Total Gaji    : %.0f\n", (this.getGaji() + this.getTunjangan()));
        System.out.println("Bagian        : " + this.getBagian());
        System.out.println("--------------------------------");
        this.viewStaff();
    }

    public double getGaji() {
        return super.getGaji() + tunjangan;
    }
}