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
public class switchCase {
    public static void main(String[] args) {
        String input;
        Scanner inputUser = new Scanner(System.in);
        
        System.out.print("Sebut nama = ");
        input = inputUser.next();
        
        switch(input){
            case "a":
                System.out.println("Hello World!");
                break;
            default:
                System.out.println("selesai");
        }
    }
}
