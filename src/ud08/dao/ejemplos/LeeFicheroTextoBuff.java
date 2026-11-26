package ud08.dao.ejemplos;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LeeFicheroTextoBuff {
    public static void main(String[] args) {
        BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader("HolaMundo.java"));
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Archivo inexistente");
        } catch (IOException e) {
            System.err.println("Error de E/S");
        } finally {
            try {
                if (br != null) br.close();
            } catch (Exception e) {
                System.err.println("Error al cerrar el fichero");
            }
        }
    }
}
