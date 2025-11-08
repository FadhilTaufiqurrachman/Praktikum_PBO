package Jobsheet6.HewanOOP4;

public class Main {
    public static void main(String[] args) {
        Kucing kucing = new Kucing("Milo", 2, "Oranye");
        kucing.info();
        kucing.berjalan();
        // System.out.println(kucing.nama); Error Karena Modifier Private
        System.out.println(kucing.umur);
        System.out.println();

        Anjing anjing = new Anjing("Buddy", 3, "Bergelombang");
        anjing.displayInfo();
        anjing.berjalan();
    }
}