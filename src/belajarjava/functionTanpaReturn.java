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
public class functionTanpaReturn {
    public static void main(String[] args) {
        System.out.println(simpel());
        
        fungsiVoid("Whatever");
        selamatPagi("Kawan");
        
    }
    
    private static void selamatPagi (String nama){
            System.out.println("Selamat pagi, "+nama);
    }
    
    // fungsi atau method tanpa kembalian
    private static void fungsiVoid (String input){
        System.out.println(input);
    }
    
    private static float simpel(){
        return 13.4f;
    }
}
