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
public class operatorPerbandingan {
    public static void main(String[] args) {
        
        int a, b;
        boolean hasilPerbandingan;
        
        //operator equal atau persamaan
        System.out.println("-------PERSAMAAN-------");
        a = 10;
        b = 10;
        hasilPerbandingan = ( a == b );
        System.out.printf("%d == %d ---> %s \n", a, b, hasilPerbandingan);
        
        a = 12;
        b = 10;
        hasilPerbandingan = ( a == b );
        System.out.printf("%d == %d ---> %s \n", a, b, hasilPerbandingan);
        
        //operator not equal atau pertidaksamaan
        System.out.println("-------PERTIDAKSAMAAN-------");
        a = 10;
        b = 10;
        hasilPerbandingan = ( a != b );
        System.out.printf("%d != %d ---> %s \n", a, b, hasilPerbandingan);
        
        a = 12;
        b = 10;
        hasilPerbandingan = ( a != b );
        System.out.printf("%d != %d ---> %s \n", a, b, hasilPerbandingan);
        
        //operator less than atau kurang dari
        System.out.println("-------KURANG DARI-------");
        a = 9;
        b = 10;
        hasilPerbandingan = ( a < b );
        System.out.printf("%d < %d ---> %s \n", a, b, hasilPerbandingan);
        
        a = 12;
        b = 10;
        hasilPerbandingan = ( a < b );
        System.out.printf("%d < %d ---> %s \n", a, b, hasilPerbandingan);
        
        //operator greater than atau lebih dari
        System.out.println("-------LEBIH DARI-------");
        a = 9;
        b = 10;
        hasilPerbandingan = ( a > b );
        System.out.printf("%d > %d ---> %s \n", a, b, hasilPerbandingan);
        
        a = 12;
        b = 10;
        hasilPerbandingan = ( a > b );
        System.out.printf("%d > %d ---> %s \n", a, b, hasilPerbandingan);
        
        //operator less than equal atau kurang dari sama dengan
        System.out.println("-------KURANG DARI SAMA DENGAN-------");
        a = 9;
        b = 10;
        hasilPerbandingan = ( a <= b );
        System.out.printf("%d <= %d ---> %s \n", a, b, hasilPerbandingan);
        
        a = 12;
        b = 10;
        hasilPerbandingan = ( a <= b );
        System.out.printf("%d <= %d ---> %s \n", a, b, hasilPerbandingan);
        
        //operator greater than equal atau lebih dari sama dengan
        System.out.println("-------LEBIH DARI SAMA DENGAN-------");
        a = 9;
        b = 10;
        hasilPerbandingan = ( a >= b );
        System.out.printf("%d >= %d ---> %s \n", a, b, hasilPerbandingan);
        
        a = 12;
        b = 10;
        hasilPerbandingan = ( a >= b );
        System.out.printf("%d >= %d ---> %s \n", a, b, hasilPerbandingan);
    }
}
