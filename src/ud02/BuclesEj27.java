package ud02;

import java.util.Scanner;

public class BuclesEj27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("DEVOLUCIÓN");
        System.out.println();
        System.out.println("--------");
        System.out.println();

        System.out.println("Introduzca el importe:");
        int importe = sc.nextInt();

        int billetes20 = importe / 20;
        importe = importe % 20;

        int billetes10 = importe / 10;
        importe = importe % 10;

        int billetes5 = importe / 5;
        importe = importe % 5;

        int monedas2 = importe / 2;
        importe = importe % 2;

        int monedas1 = importe / 1;
        importe = importe % 1;

        System.out.println("Billetes de 20: " + billetes20);
        System.out.println("Billetes de 10: " + billetes10);
        System.out.println("Billetes de 5: " + billetes5);
        System.out.println("Monedas de 2: " + monedas2);
        System.out.println("Monedas de 1: " + monedas1);
        System.out.println("Cerrando aplicación...");

        sc.close();
    }
}
