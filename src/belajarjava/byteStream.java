/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package belajarjava;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
/**
 *
 * @author WIZARD
 */
public class byteStream {
    public static void main(String[] args) throws IOException {
        FileInputStream fileInput = null;
        FileOutputStream fileOutput = null;
        
        fileInput = new FileInputStream("input.txt");

        // Membaca file
        int data = fileInput.read();

        while(data != -1){
            System.out.println((char) data);
            data = fileInput.read();
        }

        // Menutup File
        fileInput.close();

        // Salah satu contoh skenario program pembukaan file
        System.out.println("=== Membaca dan menyalin input2.txt ===");
        try {
            // Membuka File
            fileInput = new FileInputStream("input2.txt");
            fileOutput = new FileOutputStream("output2.txt");
            
            // Membaca File dan menampilkan ke console
            int buffer = fileInput.read();
            while (buffer != -1){
                System.out.print((char) buffer); // Menampilkan isi file ke console
                fileOutput.write(buffer); // Menulis ke file output
                buffer = fileInput.read();
            }
            System.out.println("\nFile berhasil dibaca dan disalin!");
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            if (fileInput != null){
                fileInput.close();
            }
            if (fileOutput != null) {
                fileOutput.close(); // DIPERBAIKI: seharusnya fileOutput.close(), bukan fileInput.close()
            }
        }
        
        // yang terakhir (try with resources)
        System.out.println("\n=== Try with resources example ===");
        try (
                FileInputStream in = new FileInputStream("input.txt");
                FileOutputStream out = new FileOutputStream("output.txt")
                ){
            // Membaca file
            int data2 = in.read();
            while(data2 != -1){
                System.out.print((char) data2); // Menampilkan ke console
                out.write(data2); // DIPERBAIKI: write data2 langsung, bukan cast ke char
                data2 = in.read();
            }
            System.out.println("\nTry-with-resources selesai!");
            
        } catch (IOException e) {
            System.out.println("Error pada try-with-resources: " + e.getMessage());
        }
    }
}