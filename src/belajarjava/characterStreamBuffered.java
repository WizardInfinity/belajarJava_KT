/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package belajarjava;

import java.io.*;
import java.util.Arrays;

/**
 *
 * @author WIZARD
 */
public class characterStreamBuffered {
    public static void main(String[] args) throws IOException {

        // Membaca file dulu
        FileReader fileInput = new FileReader("input3.txt");
        BufferedReader bufferedReader = new BufferedReader(fileInput);
        bufferedReader.mark(200);
        // membaca kedalam string
        String data = bufferedReader.readLine();
        System.out.println(data);

        // membaca kedalam char
        bufferedReader.reset();
        char[] dataChar = new char[23];
        bufferedReader.read(dataChar,0,23);
        System.out.println(Arrays.toString(dataChar));

        // membaca baris
        bufferedReader.reset();
        System.out.println(bufferedReader.readLine());
        System.out.println(bufferedReader.readLine());


        // menulis file
        FileWriter fileOutput = new FileWriter("output3.txt");
        BufferedWriter bufferedWriter = new BufferedWriter(fileOutput);

        bufferedReader.reset();
        String baris1 = bufferedReader.readLine();

        bufferedWriter.write(baris1,0,baris1.length());
        bufferedWriter.flush();

        // menambah new line, enter;
        bufferedWriter.newLine();

        String baris2 = bufferedReader.readLine();
        bufferedWriter.write(baris2,0,baris2.length());
        bufferedWriter.flush();

        bufferedWriter.close();
        bufferedReader.close();
        fileInput.close();
        fileOutput.close();


    }
}
