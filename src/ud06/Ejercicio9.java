package ud06;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Ejercicio9 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("sinonimos.txt"));

        Map<String, List<String>> sinonimos = new TreeMap<>();

        while (sc.hasNextLine()) {
            String cadena = sc.nextLine();

            String[] palabras = cadena.split(":");
            List<String> lSinonimos = new ArrayList<>(List.of(palabras[1].split(";")));

            if (!sinonimos.containsKey(palabras[0]))
                sinonimos.put(palabras[0], lSinonimos);

        }

        for (String p : sinonimos.keySet()) {
            List<String> lista = sinonimos.get(p);
            System.out.print(p + ": ");

            for (int i = 0; i < lista.size(); i++)
                System.out.print(i < lista.size() - 1 ? lista.get(i) + ", " : lista.get(i) + "\n"); 
        }
    }
}
