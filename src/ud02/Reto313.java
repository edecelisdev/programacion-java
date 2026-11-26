package ud02;

import java.util.Scanner;

public class Reto313 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numVeces = sc.nextInt();

        for (int i = 0; i < numVeces; i++) {
            int ingresos = sc.nextInt();
            int gastos = sc.nextInt();

            int cuenta = ingresos + gastos;

            if (cuenta >= 0) {
                System.out.println("SI");
            } else {
                System.out.println("NO");
            }
        }

        sc.close();
    }
}
