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
public class controlFlow {
    public static void main(String[] args) {
        // break, continue, return
        
        int a = 0;
        
        while (true) {            
            a++;
            if (a == 10) {
                break; // digunakan untuk memaksa keluar dari loop
            } else if( a == 5){
                continue; // digunakan untuk memaksa memulai aksi dari awal
            } else if ( a == 7){
                return;
            }
            System.out.println("looping ke-"+a);
        }
        System.out.println("ini akhir looping");
    }
}
