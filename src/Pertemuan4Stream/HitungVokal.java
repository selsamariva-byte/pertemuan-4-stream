package Pertemuan4Stream;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class HitungVokal {
    public static void main(String[] args) {

        String pathFile = "src/input.txt";
        int a = 0, i = 0, u = 0, e = 0, o = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(pathFile))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.toLowerCase();

                for (int x = 0; x < line.length(); x++) {
                    char c = line.charAt(x);

                    switch (c) {
                        case 'a':
                            a++;
                            break;
                        case 'i':
                            i++;
                            break;
                        case 'u':
                            u++;
                            break;
                        case 'e':
                            e++;
                            break;
                        case 'o':
                            o++;
                            break;
                    }
                }
            }

            System.out.println("Jumlah huruf vokal:");
            System.out.println("a = " + a);
            System.out.println("i = " + i);
            System.out.println("u = " + u);
            System.out.println("e = " + e);
            System.out.println("o = " + o);

        } catch (IOException error) {
            error.printStackTrace();
        }
    }
}