package retos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Reto756 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (sc.hasNextInt()) {
            List<Integer> numeros = new ArrayList<>();
            
            for (int k = 0; k < 16; k++) {
                numeros.add(sc.nextInt());
            }
            

            int inversiones = 0;
            for (int i = 0; i < 16; i++) {
                for (int j = i + 1; j < 16; j++) {

                    if (numeros.get(i) != 16 && numeros.get(j) != 16) {
                        if (numeros.get(i) > numeros.get(j)) {
                            inversiones++;
                        }
                    }
                }
            }

            if (inversiones % 2 == 0) {
                System.out.println("SI");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}
