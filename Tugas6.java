package TUGASP9;

public class Tugas6 {
    String judul;
    String penulis;

    public Tugas6(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return judul + " - " + penulis;
    }
}

class Komik6 extends Tugas6 {
    int jumlahHalaman;

    public Komik6(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return super.getInfoProduk() + " - " + jumlahHalaman + " halaman";
    }
}

class Games6 extends Tugas6 {
    int waktuMain;

    public Games6(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return super.getInfoProduk() + " - " + waktuMain + " jam main";
    }
}