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
public class tipeData {
    public static void main(String[] args) {
        //tipe data di java 
        //integer, byte, short, long, double, float, char, boolean
        
        //integer
        int i = 10;
        System.out.println("=====INTEGER=====");
        System.out.println("Nilai integer i = " + (i+1));
        System.out.println("Nilai max = " + Integer.MAX_VALUE);
        System.out.println("Nilai min = " + Integer.MIN_VALUE);
        System.out.println("Besar integer = " + Integer.BYTES + " bytes");
        System.out.println("Besar integer = " + Integer.SIZE + " bit");
        
        //byte
        byte b = 10;
        System.out.println("=====BYTE=====");
        System.out.println("Nilai byte b = " + b);
        System.out.println("Nilai max = " + Byte.MAX_VALUE);
        System.out.println("Nilai min = " + Byte.MIN_VALUE);
        System.out.println("Besar byte = " + Byte.BYTES + " bytes");
        System.out.println("Besar byte = " + Byte.SIZE + " bit");
        
        //short
        short s = 10;
        System.out.println("=====SHORT=====");
        System.out.println("Nilai short s = " + s);
        System.out.println("Nilai max = " + Short.MAX_VALUE);
        System.out.println("Nilai min = " + Short.MIN_VALUE);
        System.out.println("Besar short = " + Short.BYTES + " bytes");
        System.out.println("Besar short = " + Short.SIZE + " bit");
    
        //long
        long  l  = 10L;
        System.out.println("=====LONG=====");
        System.out.println("Nilai long l = " + l);
        System.out.println("Nilai max = " + Long.MAX_VALUE);
        System.out.println("Nilai min = " + Long.MIN_VALUE);
        System.out.println("Besar long = " + Long.BYTES + " bytes");
        System.out.println("Besar long = " + Long.SIZE + " bit");
    
        //double    
        double  d  = -10.5d;
        System.out.println("=====DOUBLE=====");
        System.out.println("Nilai double d = " + d);
        System.out.println("Nilai max = " + Double.MAX_VALUE);
        System.out.println("Nilai min = " + Double.MIN_VALUE);
        System.out.println("Besar double = " + Double.BYTES + " bytes");
        System.out.println("Besar double = " + Double.SIZE + " bit");
    
        //float    
        float  f  = -8.5f;
        System.out.println("=====FLOAT=====");
        System.out.println("Nilai float f = " + f);
        System.out.println("Nilai max = " + Float.MAX_VALUE);
        System.out.println("Nilai min = " + Float.MIN_VALUE);
        System.out.println("Besar float = " + Float.BYTES + " bytes");
        System.out.println("Besar float = " + Float.SIZE + " bit");
    
        //char    
        char  c  = 'c';
        System.out.println("=====CHAR=====");
        System.out.println("Nilai char c = " + c);
        System.out.println("Nilai max = " + Character.MAX_VALUE);
        System.out.println("Nilai min = " + Character.MIN_VALUE);
        System.out.println("Besar char = " + Character.BYTES + " bytes");
        System.out.println("Besar char = " + Character.SIZE + " bit");
        
        //boolean    
        boolean  val = true;
        System.out.println("=====BOOLEAN=====");
        System.out.println("Tampilkan true = " + val);
        System.out.println("Tampilkan false = " + !val);
    }
}
