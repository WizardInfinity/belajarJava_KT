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
public class bintang {

    public static void main(String[] args) {
        int i, j;
        
        for ( i = 0; i < 5; i++) {
            for ( j = 0; j < 5; j++) {
                System.out.print("*");
                if(i == j){
                    break;
                }
            }
            System.out.print("\n");
        }
        System.out.print("\n");
        
        for ( i = 0; i < 5; i++) {
            for ( j = 0; j < 5; j++) {
                System.out.print("*");
                if( ( i + j ) == 4 ){
                    break;
                }
            } 
            System.out.print("\n");
        }
        System.out.print("\n");
        
        for ( i = 0; i < 9; i++) {
            for ( j = 0; j < 9; j++) {
                System.out.print("*");
                if(i == j){
                    break;
                } else if ( (i + j) == 8){
                    break;
                }
            }
            System.out.print("\n");
        }
    }
}
