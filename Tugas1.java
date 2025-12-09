/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP9;

/**
 *
 * @author Acer
 */
public class Tugas1 {
    String jenisKaki;

    public Tugas1(String jenisKaki) {
        this.jenisKaki = jenisKaki;
    }
    
    void tampilJenisKaki(){
        System.out.print("- hewan berkaki " + jenisKaki);
    }
}

class HewanKakiDua extends Tugas1{

    public HewanKakiDua() {
        super("dua");
    }
    
    void data(){
        System.out.println(": kangguru, ayam, bebek, dll");
    } 
}
class HewanKakiEmpat extends Tugas1{

    public HewanKakiEmpat() {
        super("empat");
    }
    
    void data(){
        System.out.println(": kucing, anjing, kuda, dll");
    } 
}
class HewanKakiEnam extends Tugas1{

    public HewanKakiEnam() {
        super("enam");
    }
    
    void data(){
        System.out.println(": capung, nyamuk, kupu-kupu, dll");
    } 
}
class HewanKakiDelapan extends Tugas1{

    public HewanKakiDelapan() {
        super("delapan");
    }
    
    void data(){
        System.out.println(": kepiting, belalang, laba-laba, dll");
    } 
}
