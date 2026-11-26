package ud02;

import java.util.Scanner;

public class BuclesEj25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca la cantidad de números de Fibonacci:");
        int n = sc.nextInt();
        int f0 = 0, f1 = 1;

        if (n >= 1)
            System.out.print("f(0) = " + f0 + " ");

        if (n >= 2)
            System.out.print(" f(1) = " + f1 + " ");
            
        for (int i = 2; i < n; i++) {
            int fn = f1 + f0;

            System.out.print(" f(" + i + ") = " + fn + " ");

            f0 = f1;
            f1 = fn;
        }

        sc.close();
    }
}
