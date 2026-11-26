package ud06;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;


public class Reto291 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int casos;
        while ((casos = sc.nextInt()) != 0) {

            Map<String, Set<Integer>> mapa = new TreeMap<>();

            for (int i = 0; i <= casos; i++) {
                String cadena = sc.nextLine();
                cadena = cadena.toLowerCase();
                String[] palabras = cadena.split(" ");

                for (String p : palabras) {
                    if (p.length() > 2) {
                        if (!mapa.containsKey(p)) {
                            Set<Integer> set = new LinkedHashSet<>();
                            mapa.put(p, set);
                        }

                        mapa.get(p).add(i);
                    }
                }
            }

            for (String p : mapa.keySet()) {
                System.out.print(p);

                for (Integer i : mapa.get(p))
                    System.out.print(" " + i); 

                System.out.println();
            }
            System.out.println("----");
        }
    }
}
