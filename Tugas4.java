package TUGASP9;

public class Tugas4 {
    String nama;

    public Tugas4(String nama) {
        this.nama = nama;
    }

    public String makan() {
        return nama + " sedang makan";
    }
}

class Kucing extends Tugas4 {

    public Kucing(String nama) {
        super(nama);
    }

    public String display() {
        return nama;
    }
}