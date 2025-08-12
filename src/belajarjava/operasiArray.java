/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package belajarjava;

import java.util.Arrays;

/**
 *
 * @author WIZARD
 */
public class operasiArray {

    public static void main(String[] args) {
        int arrayAngka1 [] = {1, 2, 3, 4, 5};

        // merubah array menjadi string
        System.out.println("\nMerubah array menjadi string\n==============");
        printArray(arrayAngka1);

        // mengkopi array
        System.out.println("\nMengkopi array\n==============");
        int arrayAngka2 [] = new int[5];
        printArray(arrayAngka1);
        printArray(arrayAngka2);

        System.out.println("\nmengkopi dengan loop");
        System.arraycopy(arrayAngka1, 0, arrayAngka2, 0, arrayAngka1.length);
        printArray(arrayAngka1);
        System.out.println(Arrays.toString(arrayAngka1));
        printArray(arrayAngka2);
        System.out.println(Arrays.toString(arrayAngka2));

        System.out.println("\nmengkopi dengan copyOf");
        int arrayAngka3 [] = Arrays.copyOf(arrayAngka1, 3);
        printArray(arrayAngka1);
        System.out.println(Arrays.toString(arrayAngka1));
        printArray(arrayAngka3);
        System.out.println(Arrays.toString(arrayAngka3));

        System.out.println("\nmengkopi dengan copyOfRange");
        int arrayAngka4 [] = Arrays.copyOfRange(arrayAngka1, 2, 5);
        printArray(arrayAngka1);
        System.out.println(Arrays.toString(arrayAngka1));
        printArray(arrayAngka4);
        System.out.println(Arrays.toString(arrayAngka4));

        // fill array
        System.out.println("\nFill array\n==============");
        int arrayAngka5 [] = new int[10];
        printArray(arrayAngka5);
        Arrays.fill(arrayAngka5, 5);
        printArray(arrayAngka5);

        // komparasi array
        System.out.println("\nkomparasi array\n==============");
        int arrayAngka6 [] = {1, 2, 3, 4, 9};
        int arrayAngka7 [] = {1, 2, 3, 4, 5};

        System.out.println("\nmembandingkan antara dua buah array");
        System.out.println(Arrays.equals(arrayAngka6, arrayAngka7));

        if (Arrays.equals(arrayAngka6, arrayAngka7)) {
            System.out.println("array ini sama");
        } else {
            System.out.println("array ini beda");
        }

        System.out.println("\nngecek mana array yang lebih besar");
        if (Arrays.equals(arrayAngka6, arrayAngka7)) {
            System.out.println("0 (array sama)");
        } else {
            // Manual comparison logic
            System.out.println("Gunakan loop manual untuk membandingkan");
        }

        System.out.println("\nngecek mana index yang berbeda");
        int mismatchIndex = -1;
        int minLength = Math.min(arrayAngka6.length, arrayAngka7.length);
        for (int i = 0; i < minLength; i++) {
            if (arrayAngka6[i] != arrayAngka7[i]) {
                mismatchIndex = i;
                break;
            }
        }
        System.out.println(mismatchIndex);

        // sort array
        System.out.println("\nsort array\n==============");
        int arrayAngka8 [] = {1, 6, 4, 5, 3, 5, 2, 6};
        printArray(arrayAngka8);
        Arrays.sort(arrayAngka8);
        printArray(arrayAngka8);

        // search array
        System.out.println("\nsearch array\n==============");
        int angka = 3;
        int posisi = Arrays.binarySearch(arrayAngka8, angka);
        System.out.println("angka " + angka + " ada di index " + posisi);

    }

    private static void printArray(int dataArray []) {
        System.out.println("array = " + Arrays.toString(dataArray));
    }
}
