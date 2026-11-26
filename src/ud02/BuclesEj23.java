package ud02;

import java.util.Scanner;

public class BuclesEj23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca un número:");
        int numA = sc.nextInt();

        System.out.println("Introduzca otro número:");
        int numB = sc.nextInt();

        if (numA == 0) {
            System.out.println("El MCD es " + numB);
        } else if (numB == 0) {
            System.out.println("El MCD es " + numA);
        } else {
            do {
                int aux = numA;
                numA = numB;
                numB = aux % numB;
            } while (numB != 0);

            System.out.println("El MCD es " + numA);

            sc.close();
        }       
    }
}
