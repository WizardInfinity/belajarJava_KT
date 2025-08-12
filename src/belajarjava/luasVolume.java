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
public class luasVolume {
    public static void main(String[] args) {
        
        Scanner userInput = new Scanner(System.in);
        int panjang, lebar, tinggi,  luas, volume;
        
        System.out.println("MENGHITUNG LUAS PERSEGI PANJANG");
        System.out.print("Masukkan nilai panjang = ");
        panjang = userInput.nextInt();
        System.out.print("Masukkan nilai lebar = ");
        lebar = userInput.nextInt();
        
        luas = panjang * lebar;
        System.out.println("hasil luas persegi panjang = "+luas + "cm²");
        
        System.out.println("MENGHITUNG VOLUME BALOK");
        System.out.print("Masukkan nilai tinggi = ");
        tinggi = userInput.nextInt();
        volume = luas * tinggi;
        System.out.println("hasil volume balok = "+ volume + "cm³");
    }
}
