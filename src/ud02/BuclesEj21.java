package ud02;

import java.util.Scanner;

public class BuclesEj21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el número de pisos:");
        int pisos = sc.nextInt();
        int y = 1;
        int espacio = pisos;

        for (int i = 0; i < pisos; i++) {
            espacio--;
            for (int z = 0; z < espacio; z++) {
                System.out.print(" ");
            }
      
            for (int x = 0; x < y; x++) {
                System.out.print("*");
            }
            System.out.println();

            y += 2;
        }

        sc.close();
    }
}
