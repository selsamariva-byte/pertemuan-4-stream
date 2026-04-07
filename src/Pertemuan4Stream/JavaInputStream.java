/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
//package javainputstream;

/**
 *
 * @author mariv
 */
package Pertemuan4Stream;

import java.io.FileInputStream;
import java.io.IOException;

public class JavaInputStream {

    public static void main(String args[]) {

        try {
            // Membuat input stream yang membaca dr file
            FileInputStream fileInput = new FileInputStream("C:\\DataJava\\input.txt");
            int data = fileInput.read(); // Baca byte ke 1

            while (data != -1) // ulangi : hingga end of file (EOF) dicapai
            {
                System.out.write(data); // menampilkan byte data ke console
                data = fileInput.read(); // baca byte berikutnya
                // System.out.print((char)data);
            }

            fileInput.close(); // Close the file
        } catch (IOException ioe) {
            System.err.println("I/O error - " + ioe);
        }
    }

}
