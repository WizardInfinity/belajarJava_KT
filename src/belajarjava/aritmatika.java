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
public class aritmatika {
    public static void main(String[] args) {
       //Operator aritmatika
       
       int a = 13;
       int b = 4;
       int hasil;
       
       //penjumlahan
       hasil = a + b ;
        System.out.print("Penjumlahan dari ");
        System.out.println(a + " + " +  b + " = " + hasil );
        
        //pengurangan
        hasil = a - b;
        System.out.print("Pengurangan dari ");
        System.out.printf("%d - %d = %d  \n",  a, b, hasil);
        
        //perkalian
        hasil = a * b;
        System.out.print("Perkalian dari ");
        System.out.printf("%d * %d = %d  \n",  a, b, hasil);
        
        //pembagian
        hasil = a / b;
        System.out.print("Pembagian dari ");
        System.out.printf("%d / %d = %d  \n",  a, b, hasil);
        
        //modulus
        hasil = a % b;
        System.out.print("Sisa pembagian (modulus) dari ");
        System.out.printf("%d %% %d = %d  \n",  a, b, hasil);
    }
}
