/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package belajarjava;

/**
 *
 * @author WIZARD
 */
public class forLoop {
    public static void main(String[] args) {
        
        System.out.println("LOOP PERTAMA");
        for (int nilai = 0; nilai <= 10; nilai++) {
            System.out.println("Ini adalah angka ke-"+nilai);
        }
        
        System.out.println("LOOP KEDUA");
        for (int nilai = 0; nilai < 10; nilai++) {
            System.out.println("Ini adalah angka ke-"+nilai);
        }
        
        System.out.println("LOOP KETIGA");
        for (int nilai = 10; nilai > 0; nilai--) {
            System.out.println("Ini adalah angka ke-"+nilai);
        }
    }
}
