package ud02;

import java.util.Scanner;

public class BuclesEj5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int par;

        System.out.println("Introduzca un número: ");
        int n1 = sc.nextInt();
        System.out.println("Introduzca otro número: ");
        int n2 = sc.nextInt();

        do {
            par = n1 % 2;
            if (par == 0) {
                System.out.print(n1 + " ");
            }
            n1++;
        } while (n1 <= n2);

        sc.close();
    }
}
