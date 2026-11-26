package ud02;

import java.util.Scanner;

public class BuclesEj22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca la altura del árbol:");
        int pisos = sc.nextInt();
        int y = 1;

        for (int i = 0; i < pisos; i++) {

            for (int z = 0; z < pisos - i; z++) {
                System.out.print(" ");
            }
            for (int x = 0; x < y; x++) {
                System.out.print("*");
            }
            System.out.println();

            y += 2;
        }

        for (int p = 0; p < 2; p++) {
            for (int l = 0; l < pisos; l++) {
                System.out.print(" ");
            }
            System.out.println("|");        
        }

        sc.close();
    }
}
