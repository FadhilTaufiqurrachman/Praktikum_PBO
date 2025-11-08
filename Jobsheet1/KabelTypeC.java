package Jobsheet1;

public class KabelTypeC extends KabelCharger{
    private String kecepatanCharging;

    public void setKecepatanCharging(String newValue) {
        kecepatanCharging = newValue;
    }

    public void mengisiDayaDenganCepat() {
        System.out.println("Kabel Type C Dengan Kecepatan Charging " + kecepatanCharging + " Ampere Sedang Mengisi Daya Dengan Cepat");
    }

    public void cetakInformasi() {
        super.cetakInformasi();
        System.out.println("Merek               : Kabel Type C");
        System.out.println("Kecepatan Charging  : " + kecepatanCharging + " Ampere" );
    }
}