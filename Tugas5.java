package TUGASP9;

public class Tugas5 {
    String judul;
    String penulis;

    public Tugas5(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return judul + " - " + penulis;
    }
}

class Komik extends Tugas5 {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }
}

class Games extends Tugas5 {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }
}