package retos;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class DiseminacionDeLuces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int casos = sc.nextInt();

            if (casos == 0)
                break;

            Map<Integer, List<Integer>> tira = new LinkedHashMap<>();
            long suma = 0;

            for (int i = 1; i <= casos; i++) {
                int luz = sc.nextInt();

                if (!tira.containsKey(luz)) {
                    List<Integer> posiciones = new ArrayList<>();
                    tira.put(luz, posiciones);
                }
                
                tira.get(luz).add(i);
            }       
            
            for (Integer luz : tira.keySet()) {
                List<Integer> posiciones = tira.get(luz);
                int mayor = 0;
                if (posiciones.size() > 1) {
                    mayor = posiciones.get(posiciones.size() - 1) - posiciones.get(0);
                }
                suma += mayor;
            }
            
            System.out.println(suma);
        }
        sc.close();
    }
}
