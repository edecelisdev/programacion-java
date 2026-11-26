package ud02;

import java.util.Scanner;

public class BuclesEj9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe un número: ");
        int num = sc.nextInt();

        boolean esPrimo = true;
        if (num <= 1) {
            esPrimo = false;
        } else if (num == 2) {
            esPrimo = true;
        } else if (num % 2 == 0) {
            esPrimo = false;
        } else {
            for (int i = 3; i * i <= num; i += 2) {
                if (num % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }

        System.out.println((esPrimo ? "Es primo" : "No es primo"));

        sc.close();
    }
}
