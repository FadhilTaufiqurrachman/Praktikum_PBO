package Jobsheet6.HewanOOP1;

public class Anjing extends Hewan {
    public Anjing (String nama) {
        super(nama);
    }

    @Override
    void bersuara() {
        System.out.println("Gukk...Guukkk!");
    }

    void menggonggong() {
        System.out.println("Gukk...Guukkk!");
    }
}