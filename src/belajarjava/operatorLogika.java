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
public class operatorLogika {
    public static void main(String[] args) {
        // AND, OR, XOR, Not
        
        boolean a, b, c;
        
        // OR ( || )
        System.out.println("=====OR=====");
        a = false;
        b = false;
        c = ( a || b );
        System.out.println(a + " || " + b + " = " + c);
        a = true;
        b = false;
        c = ( a || b );
        System.out.println(a + " || " + b + " = " + c);
        a = false;
        b = true;
        c = ( a || b );
        System.out.println(a + " || " + b + " = " + c);
        a = true;
        b = true;
        c = ( a || b );
        System.out.println(a + " || " + b + " = " + c);
        
        // AND ( && )
        System.out.println("=====AND=====");
        a = false;
        b = false;
        c = ( a && b );
        System.out.println(a + " && " + b + " = " + c);
        a = true;
        b = false;
        c = ( a && b );
        System.out.println(a + " && " + b + " = " + c);
        a = false;
        b = true;
        c = ( a && b );
        System.out.println(a + " && " + b + " = " + c);
        a = true;
        b = true;
        c = ( a && b );
        System.out.println(a + " && " + b + " = " + c);
        
        // XOR ( ^ )
        System.out.println("=====XOR=====");
        a = false;
        b = false;
        c = ( a ^ b );
        System.out.println(a + " ^ " + b + " = " + c);
        a = true;
        b = false;
        c = ( a ^ b );
        System.out.println(a + " ^ " + b + " = " + c);
        a = false;
        b = true;
        c = ( a ^ b );
        System.out.println(a + " ^ " + b + " = " + c);
        a = true;
        b = true;
        c = ( a ^ b );
        System.out.println(a + " ^ " + b + " = " + c);
        
        // Not
        System.out.println("=====NOT=====");
        a = true;
        c = !a;
        System.out.println(a + " ---> (!)  = " + c);
        
        a = false;
        c = !a;
        System.out.println(a + " ---> (!)  = " + c);
    }
}
