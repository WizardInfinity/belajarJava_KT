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
public class function {
    
     public static int  hitung(int input) {
        int hasil;
        hasil = input *  input;
        return hasil;
    }
     
    public static void main(String[] args) {
        int x, y;
        
        x = 5;
        y = hitung (x);
        
        System.out.println("x = "+ x +", y = "+ y);
        
        x = 10;
        y = hitung (x);
        
        System.out.println("x = "+ x +", y = "+ y);
        
        x = 20;
        y = hitung (x);
        
        System.out.println("x = "+ x +", y = "+ y);
        
    }
}
