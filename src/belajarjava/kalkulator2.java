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
public class kalkulator2 {
    public static void main(String[] args) {
        Scanner inputUser;
        float a, b, hasil;
        String operator;
        
        inputUser = new Scanner(System.in);
        
        System.out.print("Nilai a = ");
        a = inputUser.nextFloat();
        System.out.print("Operator = ");
        operator = inputUser.next();
        System.out.print("Nilai b = ");
        b = inputUser.nextFloat();
        
        switch(operator){
            case"+":
                    //penjumlahan
                    hasil = a+b;
                    System.out.println("Hasil = "+hasil);
                    break;
            case"-":
                    //pengurangan
                    hasil = a-b;
                    System.out.println("Hasil = "+hasil);
                    break;
            case"*":
                    //perkalian
                    hasil = a*b;
                    System.out.println("Hasil = "+hasil);
                    break;
            case"/":
                    //pembagian
                    hasil = a/b;
                    System.out.println("Hasil = "+hasil);
                    break;
            default:
                    System.out.println("Operator" + operator + " tidak ditemukan");
        }
    }
}
