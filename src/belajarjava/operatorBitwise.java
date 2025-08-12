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
public class operatorBitwise {
    public static void main(String[] args) {
        // Operator untuk melakukan operasi pada nilai bit
        
        byte a = 24;
        byte b;
        byte c;
        String a_bits, b_bits, c_bits;
        
        // Operator SHIFT LEFT 
        System.out.println("=====SHIFT LEFT=====");
        a_bits = String.format("%8s", Integer.toBinaryString(a) ).replace(' ', '0');
        System.out.printf("%s = %d \n", a_bits, a);
        b = (byte)(a << 1);
        b_bits = String.format("%8s", Integer.toBinaryString(b) ).replace(' ', '0');
        System.out.printf("%s = %d \n", b_bits, b);
        
        // Operator SHIFT RIGHT 
        System.out.println("=====SHIFT RIGHT=====");
        a_bits = String.format("%8s", Integer.toBinaryString(a) ).replace(' ', '0');
        System.out.printf("%s = %d \n", a_bits, a);
        b = (byte)(a >> 1);
        b_bits = String.format("%8s", Integer.toBinaryString(b) ).replace(' ', '0');
        System.out.printf("%s = %d \n", b_bits, b);
        
        // Operator BITWISE OR 
        System.out.println("=====BITWISE OR=====");
        a_bits = String.format("%8s", Integer.toBinaryString(a) ).replace(' ', '0');
        System.out.printf("%s = %d \n", a_bits, a);
        b = 2;
        b_bits = String.format("%8s", Integer.toBinaryString(b) ).replace(' ', '0');
        System.out.printf("%s = %d \n", b_bits, b);
        c = (byte)(a | b);
        c_bits = String.format("%8s", Integer.toBinaryString(c) ).replace(' ', '0');
        System.out.printf("%s = %d \n", c_bits, c);
        
        // Operator BITWISE AND 
        System.out.println("=====BITWISE AND=====");
        a_bits = String.format("%8s", Integer.toBinaryString(a) ).replace(' ', '0');
        System.out.printf("%s = %d \n", a_bits, a);
        b = 2;
        b_bits = String.format("%8s", Integer.toBinaryString(b) ).replace(' ', '0');
        System.out.printf("%s = %d \n", b_bits, b);
        c = (byte)(a & b);
        c_bits = String.format("%8s", Integer.toBinaryString(c) ).replace(' ', '0');
        System.out.printf("%s = %d \n", c_bits, c);
        
        // Operator BITWISE XOR 
        System.out.println("=====BITWISE XOR=====");
        a_bits = String.format("%8s", Integer.toBinaryString(a) ).replace(' ', '0');
        System.out.printf("%s = %d \n", a_bits, a);
        b = 2;
        b_bits = String.format("%8s", Integer.toBinaryString(b) ).replace(' ', '0');
        System.out.printf("%s = %d \n", b_bits, b);
        c = (byte)(a ^ b);
        c_bits = String.format("%8s", Integer.toBinaryString(c) ).replace(' ', '0');
        System.out.printf("%s = %d \n", c_bits, c);
        
        // Operator BITWISE NOT 
        System.out.println("=====BITWISE NOT=====");
        b = (byte) (~a);
        a_bits = String.format("%8s", Integer.toBinaryString(a) ).replace(' ', '0');
        System.out.printf("%s = %d \n", a_bits, a);
        b_bits = String.format("%8s", Integer.toBinaryString(b).substring(24) ).replace(' ', '0');
        System.out.printf("%s = %d \n", b_bits, b);
    }
}
