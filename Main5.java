package TUGASP9;

public class Main5 {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games game = new Games("GTA V", "Rockstar");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}