package ud08.dao.ejercicios1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class EstadisticasTexto {
    public static void estadisticas(String fichero) {
        try (BufferedReader br = new BufferedReader(new FileReader(fichero));) {
            int nLineas = 0;
            int nPal = 0;
            int nCar = 0;
            String maxLin = "";
            int lMaxLin = 0;
            int nMaxLin = 0;
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                nLineas++;
                int l = linea.length();
                int lSinEsp = linea.replace(" ", "").length();
                nCar += lSinEsp;
                nPal += l - lSinEsp + 1;

                if (l > lMaxLin) {
                    maxLin = linea;
                    lMaxLin = l;
                    nMaxLin = nLineas;
                }
            }
            System.out.println("Número de líneas: " + nLineas);
            System.out.println("Número de palabras: " + nPal);
            System.out.println("Número de caracteres: " + nCar);
            System.out.println("Línea más larga: " + maxLin);
            System.out.println("Número de línea: " + nMaxLin);
        } catch (IOException e) {
            System.err.println("Error E/S");
        }
        
    }

    public static void main(String[] args) {
        estadisticas("biblioteca.xml");
    }
}
