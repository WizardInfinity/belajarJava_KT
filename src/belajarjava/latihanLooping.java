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
public class latihanLooping {
    public static void main(String[] args) {
        int nilaiAwal, nilaiAkhir, total;
        
        Scanner inputUser = new Scanner(System.in);
        
        System.out.print("Masukkan nilai awal = ");
        nilaiAwal = inputUser.nextInt();
        System.out.print("Masukkan nilai akhir = ");
        nilaiAkhir = inputUser.nextInt();
        
        total = 0;
        
        while (nilaiAwal <= nilaiAkhir) {            
            total = total +nilaiAwal;
            System.out.println("ditambah "+nilaiAwal+" menjadi "+total);
            nilaiAwal++;
        }
    }
}
