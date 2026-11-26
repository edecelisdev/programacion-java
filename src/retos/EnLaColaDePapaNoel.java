package retos;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class EnLaColaDePapaNoel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            int numNinios = sc.nextInt();
            int posAitor = sc.nextInt();
            posAitor = posAitor - 1;

            Queue<Integer> ninios = new ArrayDeque<>();
            for (int j = 0; j < numNinios; j++) {
                int nRegalo = sc.nextInt();
                ninios.offer(nRegalo);
            }

            int min = 0;
            while (true) {
                int primero = ninios.poll();
                min += 2;
                primero--;

                if (posAitor == 0 && primero == 0)
                    break;
                
                if (primero > 0)
                    ninios.offer(primero);

                if (posAitor == 0)
                    posAitor = ninios.size() - 1;
                else
                    posAitor--;
            }

            System.out.println(min);
        }
        sc.close();
    }
}
