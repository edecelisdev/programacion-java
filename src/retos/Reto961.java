package retos;

import java.util.Arrays;
import java.util.Scanner;

public class Reto961 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int filas = sc.nextInt();
        int asientos = sc.nextInt();
        int clientes = sc.nextInt();

        int[] cine = new int[filas];
        for (int i = 0; i < cine.length; i++) {
            cine[i] = sc.nextInt();
        }

        Arrays.sort(cine);
        int dinero = 0;
        for (int i = 0; i < cine.length; i++) {
            if (cine[i] < asientos) {
                dinero += asientos - cine[i];
                clientes--;
            }
            if (clientes > 0) {
                break;
            }
        }

        System.out.println(dinero);
        sc.close();
    }
}
