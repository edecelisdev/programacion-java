package ud08.dao.ejercicios1;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CifradoCesar {
    public static void cesar(String ficheroEntrada, String ficheroSalida, int desplazamiento) {
        try {
            FileReader is = new FileReader(ficheroEntrada);
            FileWriter os = new FileWriter(ficheroSalida);

            int n;
            while ((n = is.read()) != -1) {
                char c = (char) n;
                if (c >= 'A' && c <= 'z')
                    n = ((n - 'a') + desplazamiento) % 26;

                c = (char) n;
                c += 'a';
                os.write((int) c);
            }

            is.close();
            os.close();
        } catch (FileNotFoundException e) {
            System.err.println("No se ha encontrado el archivo");
        } catch (IOException e) {
            System.err.println("Error de entrada/salida");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String en = sc.nextLine();
        String sal = sc.nextLine();
        int des = sc.nextInt();
        cesar(en, sal, des);
        sc.close();
    }
}
