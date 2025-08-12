/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package belajarjava;

import java.util.Scanner;

/**
 *
 * @author WIZARD
 */
public class ternary {
    public static void main(String[] args) {
        
        int input, x;
        
        Scanner userInput = new Scanner(System.in);
        System.out.print("masukkan nilai = ");
        input = userInput.nextInt();
        
        // menggunakan ternary operator
        x = (input == 10) ? (input * input) : (input/2);
        
        // jika menggunakan if
        //        if (input == 10) {
        //            x = input * input;
        //        } else{
        //            x = input / 2;
        //        }
        
        System.out.println(x);
    }
}
