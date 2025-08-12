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
public class ifElseIfStatement {

    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);
        int nilai;

        System.out.print("Masukkan nilai = ");
        nilai = userInput.nextInt();

        if (nilai == 13) {
            System.out.println("Angka nya true");
        } else if  (nilai == 4) {
            System.out.println("Angka nya true");
        } else {
            System.out.println("Angka nya false");
        }
    }
}
