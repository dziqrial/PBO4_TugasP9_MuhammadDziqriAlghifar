/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGASP9;

/**
 *
 * @author Acer
 */
public class Main1 {
    public static void main(String[] args) {
        
        HewanKakiDua k2 = new HewanKakiDua();
        HewanKakiEmpat k4 = new HewanKakiEmpat();
        HewanKakiEnam k6 = new HewanKakiEnam();
        HewanKakiDelapan k8 = new HewanKakiDelapan();
        System.out.println("Macam-macam hewan: ");
        k2.tampilJenisKaki();
        System.out.println("");
        k6.tampilJenisKaki();
        System.out.println("");
        k4.tampilJenisKaki();
        System.out.println("");
        k8.tampilJenisKaki();
        System.out.println("");
        System.out.println("Contoh hewan:");
        k2.tampilJenisKaki();
        k2.data();
        k6.tampilJenisKaki();
        k6.data();
        k4.tampilJenisKaki();
        k4.data();
        k8.tampilJenisKaki();
        k8.data();
        

    }
}
