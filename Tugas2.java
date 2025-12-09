package TUGASP9;

public class Tugas2 {
    protected double alas;
    protected double tinggi;

    protected double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

class Segitiga extends Tugas2 {

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    public void tampilkanLuas() {
        System.out.println("Luas segitiga = " + hitungLuas());
    }
}