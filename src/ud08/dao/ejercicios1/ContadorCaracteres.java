package ud08.dao.ejercicios1;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ContadorCaracteres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        try {
            FileReader is = new FileReader(s);
            int n;
            String vocales = "AEIOUaeiou";
            int cVoc = 0;
            int cTot = 0;
            int cEsp = 0;
            int cDig = 0;
            while ((n = is.read()) != -1) {
                char c = (char) n;
                
                if (vocales.contains(c + ""))
                    cVoc++;
                else if (c >= '0' && c <= '9')
                    cDig++;
                else if (c == ' ')
                    cEsp++;

                cTot++;
            }

            System.out.println("Número de caracteres: " + cTot
                + "\nNúmero de vocales: " + cVoc 
                + "\nNúmero de espacios blancos: " + cEsp
                + "\nNúmero de dígitos: " + cDig
            );

            is.close();
        } catch (FileNotFoundException e) {
            System.err.println("No existe el archivo");
        } catch (IOException e) {
            System.err.println("Error al acceder al archivo");
        }

        sc.close();
    }
}
