package ud08.dao.ejercicios1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrdenaListas {
    public static void ordenar(String ficheroEntrada, String ficheroSalida) {
        try (
            BufferedReader br = new BufferedReader(new FileReader(ficheroEntrada));
            BufferedWriter bw = new BufferedWriter(new FileWriter(ficheroSalida))
        ) {
            List<String> lineas = new ArrayList<>(br.readAllLines());
            Collections.sort(lineas);

            for (String l : lineas) {
                bw.write(l + "\n");
            }
        } catch (IOException e) {
            System.err.println("Error de E/S");
        }
    }

    public static void main(String[] args) {
        ordenar("alumnos.csv", "alumnos2.csv");
    }
}
