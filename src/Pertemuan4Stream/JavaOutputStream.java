/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan4Stream;

/**
 *
 * @author mariv
 */

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class JavaOutputStream {
    public static void main(String args[]) {

        try {
            OutputStream output = new FileOutputStream("C:\\DataJava\\Output.txt");
            System.out.println("Opened output for writing.");
            String data = "Telat ngucapin seminggu";
            output.write(data.getBytes());
            output.close();
            System.out.println("success write");
        } catch (IOException ioe)

        {
            System.err.println("I/O error - " + ioe);
        }
    }

}
