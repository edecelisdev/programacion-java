package retos;

import java.util.Arrays;
import java.util.Scanner;

public class GanandoElConcurso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int nProblemas = sc.nextInt();
            int tiempo = sc.nextInt();

            if (nProblemas == 0 && tiempo == 0)
                break;

            int[] problemas = new int[nProblemas];
            int totalTiempo = 0;
            int totalProblemas = 0;
            int menorPenalizacion = 0;

            for (int i = 0; i < nProblemas; i++)
                problemas[i] = sc.nextInt();

            Arrays.sort(problemas);
            
            for (int p : problemas) {
                if (totalTiempo + p <= tiempo) {
                    totalProblemas += 1;
                }
                totalTiempo += p;

                if (totalTiempo <= tiempo) {
                    menorPenalizacion += totalTiempo;
                }
            }

            System.out.println(totalProblemas + " " + menorPenalizacion);
        }
        sc.close();
    }
}
