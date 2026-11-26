package ud08.dao.ejercicios1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class VerFichero {
    public static void contarLineas(String fichero) {
        
        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            int i = 1;
            while ((linea = br.readLine()) != null) {
                System.out.println(i + " | " + linea);
                i++;
            }
        } catch (IOException e) {
            System.err.println("Error E/S");
        }
    }

    public static void main(String[] args) {
        contarLineas("alumnos.csv");
    }
}
