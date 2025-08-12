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
public class kalkulator1 {
    public static void main(String[] args) {
        
        Scanner inputUser;
        float a, b, hasil;
        char operator;
        
        inputUser = new Scanner(System.in);
        
        System.out.print("Nilai a = ");
        a = inputUser.nextFloat();
        System.out.print("Operator = ");
        operator = inputUser.next().charAt(0);
        System.out.print("Nilai b = ");
        b = inputUser.nextFloat();
        
        System.out.println("Input user: "+a+" "+operator+" "+b);
        
        if (operator == '+') {
            // penjumlahan
            hasil = a+b;
            System.out.println("Hasil = "+ hasil);
        } else if (operator == '-'){
            // pengurangan
            hasil = a-b;
            System.out.println("Hasil = "+ hasil);
        } else if (operator == '*'){
            // perkalian
            hasil = a*b;
            System.out.println("Hasil = "+ hasil);
        } else if (operator == '/'){
            // pembagian
           if(b== 0){
               System.out.println("tidak terdefinisikan");
           }else{
               hasil = a/b;
            System.out.println("Hasil = "+ hasil);
           }
        }else{
            System.out.println("Operator tidak ditemukan");
        }
    }
}
