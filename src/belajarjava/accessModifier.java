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
public class accessModifier {
    public static void main(String[] args) {
//        public, private, default, dan protected

        // dengan access modifier public, dapat diakses
        lain.methodPublic();

        // dengan access modifier private, tidak dapat diakses
        //lain.methodPrivate();

        // karena ada dalam package yang sama, maka dapat diakses
        lain.methodDefault();

        // karena ada dalam package yang sama, maka dapat diakses
        lain.methodProtected();

    }

}
