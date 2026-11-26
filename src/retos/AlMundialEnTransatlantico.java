package retos;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class AlMundialEnTransatlantico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()) {
            int nBalones = sc.nextInt();
            int fallo = sc.nextInt();

            if (nBalones == 0 && fallo == 0)
                break;

            Queue<Integer> balones = new ArrayDeque<>();

            for (int i = 1; i <= nBalones; i++)
                balones.offer(i);

            int tiros = 0;
            int balonAgua = 0;
            
            while (true) {
                int primero = balones.poll();

                if (tiros == fallo) {               
                    tiros = 0;
                    balonAgua = primero;
                    break;
                } else {
                    tiros++;
                    balones.offer(primero);
                }

            }

            System.out.println(balonAgua);
        }
        sc.close();
    }
}
