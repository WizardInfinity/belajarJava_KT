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
public class byteStreamBuffered {
    
    public static byte[] readAllBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int nRead;
        byte[] data = new byte[1024];
        
        while ((nRead = inputStream.read(data, 0, data.length)) != -1) {
            buffer.write(data, 0, nRead);
        }
        
        return buffer.toByteArray();
    }
    
    public static void main(String[] args) throws IOException {
        long waktuStart, waktuFinish;
        
        // Membaca dari File
        FileInputStream byteInput = new FileInputStream("input.txt");
        System.out.println(byteInput.available());
        
        // menghitung waktu pembacaan
        waktuStart = System.nanoTime();
        System.out.println(Arrays.toString(readAllBytes(byteInput))); 
        waktuFinish = System.nanoTime();
        System.out.println("waktu = " + (waktuFinish - waktuStart));
        byteInput.close();
        
        // Membaca dari memory
        FileInputStream byteInput2 = new FileInputStream("input.txt");
        BufferedInputStream bufferedInput = new BufferedInputStream(byteInput2);
        bufferedInput.mark(200);
        
        // menghitung waktu pembacaan
        waktuStart = System.nanoTime();
        System.out.println(Arrays.toString(readAllBytes(bufferedInput))); 
        waktuFinish = System.nanoTime();
        System.out.println("waktu = " + (waktuFinish - waktuStart));
        
        // baca ulang
        bufferedInput.reset();
        byte[] data = readAllBytes(bufferedInput); 
        String dataString = new String(data);
        System.out.println(dataString);
        bufferedInput.close();
        byteInput2.close();
        
        // Menulis dengan buffered output
        FileOutputStream byteOutput = new FileOutputStream("output.txt");
        BufferedOutputStream bufferedOutput = new BufferedOutputStream(byteOutput);
        
        // write data berupa byte
        bufferedOutput.write(data,0,data.length);
        bufferedOutput.flush();
        bufferedOutput.close();
        byteOutput.close();
    }
}