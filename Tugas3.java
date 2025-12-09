package TUGASP9;

public class Tugas3 {
    private double sisi;

    public Tugas3(double sisi) {
        this.sisi = sisi;
    }

    public double getVolume() {
        return sisi * sisi * sisi;
    }
}

class Kubus extends Tugas3 {
    public Kubus(double sisi) {
        super(sisi);
    }

    public void tampilkanVolume() {
        System.out.println("Volume kubus = " + getVolume());
    }
}