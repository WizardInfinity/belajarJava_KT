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
public class operasiUnary {
    public static void main(String[] args) {
        //unary = operasi yang dilakukan pada satu variable
        
        //unary + dan -
        int angka = 1;
        System.out.printf("unary '+' %d menjadi %d \n ", angka, +angka);
        System.out.printf("unary '-' %d menjadi %d \n ", angka, -angka);
        
        //unary increment dan decrement
        int angka2 = 10;
        angka2++;
        System.out.println("nilai dengan '++' menjadi = "+ angka2);
        
        int angka3 = 10;
        angka3--;
        System.out.println("nilai dengan '--' menjadi = "+ angka3);
        
        int a = 5;
        System.out.printf("nilai dengan '++' prefix  menjadi  = %d \n", ++a);
        
        int b = 5;
        System.out.printf("nilai dengan '++' postfix  menjadi  = %d \n", b++);
        System.out.printf("nilai hasil dari postfix menjadi = %d \n", b);
        
        //unary boolean dengan ! not 
        boolean c = true;
        System.out.println("nilai boolean = "+ c);
        System.out.println("nilai boolean = "+ !c);
    }
}
