package ud02;

import java.util.Scanner;

public class BuclesEj20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el número de pisos:");
        int pisos = sc.nextInt();

        for (int i = 0; i < pisos; i++) {
            
            for (int x = 0; x <= i; x++) {
                System.out.print("*");
            }
            System.out.println();
        }

        sc.close();
    }
}
