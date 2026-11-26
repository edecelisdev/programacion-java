package ud08.dao.ejemplos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReemplazaTexto {
    public static void reemplazar(String archivoFuente, String archivoDestino, String viejaCadena, String nuevaCadena) {
        BufferedReader br = null;
        BufferedWriter bw = null;
        try {
            br = new BufferedReader(new FileReader(archivoFuente));
            bw = new BufferedWriter(new FileWriter(archivoDestino));
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.replaceAll(viejaCadena, nuevaCadena);
                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error de entrada / salida");
        } finally {
            try {
               if (br != null) br.close();
            } catch (IOException e) {
                System.err.println("Error al cerrar el archivo");
            }
            try {
               if (bw != null) br.close();
            } catch (IOException e) {
                System.err.println("Error al cerrar el archivo");
            }
            
            
        }
    }
    public static void main(String[] args) {
        reemplazar("reemplazar.txt", "reemplazar_nuevo.txt", "palabra", "hola");
    }
}
