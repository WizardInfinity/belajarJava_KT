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
public class whileLoop {
    public static void main(String[] args) {
        
        int a = 0;
        boolean kondisi = true;
        
        while (kondisi) {            
            System.out.println("Angka ke-"+a);
            
            if (a == 10) {
                kondisi = false;
            }
            
            a++;
        }
    }
}
