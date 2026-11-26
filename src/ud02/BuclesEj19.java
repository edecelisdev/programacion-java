package ud02;

import java.util.Scanner;

public class BuclesEj19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Introduzca un número entero positivo:");
            int numero = sc.nextInt();
            int dig = 0;

            if (numero > 0) {
                while (numero > 0) {
                numero = numero / 10;
                dig++;
                }

                System.out.println("El número tiene " + dig + " dígito(s).");
                break;
            } else {
                System.out.println("El número introducido no es entero positivo.");
            }
        }

        sc.close();
    }
}
