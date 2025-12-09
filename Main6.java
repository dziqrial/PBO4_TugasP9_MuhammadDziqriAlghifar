package TUGASP9;

public class Main6 {
    public static void main(String[] args) {
        Komik6 komik = new Komik6("One Piece", "Oda", 1080);
        Games6 game = new Games6("Zelda BOTW", "Nintendo", 120);

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}