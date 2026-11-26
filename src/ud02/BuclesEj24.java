package ud02;

import java.util.Scanner;

public class BuclesEj24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca un número:");
        int numA = sc.nextInt();
        int valorA = numA;

        System.out.println("Introduzca otro número:");
        int numB = sc.nextInt();
        int valorB = numB;
        
        do {
            int aux = numA;
            numA = numB;
            numB = aux % numB;
        } while (numB != 0);

        int mcm = valorA * (valorB / numA);

        System.out.println("El mcm es " + mcm);

        sc.close();
        }
    }
