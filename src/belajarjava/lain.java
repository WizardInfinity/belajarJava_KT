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
public class lain {
    // bagian ini dapat diakses oleh siapa pun
    public static void methodPublic(){
        System.out.println("lain:public");
    }

    // ini hanya dapat diakses oleh class yang bersangkutan
    private static void methodPrivate(){
        System.out.println("lain:private");
    }

    // ini hanya dapat diakses oleh class dalam package yang sama
    static void methodDefault(){
        System.out.println("lain:default");
    }

    // ini hanya dapat diaccess oleh class dalam package yang sama
    // dan subclassnya.
    protected static void methodProtected(){
        System.out.println("lain:protected");
    }
}
