package ud06;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) throws FileNotFoundException {

        Scanner sc = new Scanner(new File("palabras.txt"));
        Map<String, Integer> mapa = new HashMap<>();

        while (sc.hasNextLine()) {
            String p = sc.nextLine();

            if (!mapa.containsKey(p)) {
                mapa.put(p, 1);
            } else {
                int valor = mapa.get(p);
                mapa.put(p, valor + 1);
            }
        }

        for (String p : mapa.keySet()) {
            System.out.println(p + " -> " + mapa.get(p));
        }

        sc.close();
    }
}
