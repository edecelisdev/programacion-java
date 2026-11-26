package ud04.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysEj8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime la cantidad de elementos del array: ");
        int cantidad = sc.nextInt();
        int[] numeros = new int[cantidad];

        System.out.println("Introduzca los números: ");
        for (int i = 0; i < cantidad; i++)
            numeros[i] = sc.nextInt();

        int[] copia = new int[cantidad];

        int libre = 0;
        for (int i = 0; i < cantidad; i++) {
            int num = numeros[i];
            boolean encontrado = false;
            for (int j = 0; j < cantidad; j++) {
                if (num == copia[j]) {
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                copia[libre] = num;
                libre++;
            }
        }

        System.out.println(Arrays.toString(numeros));
        System.out.println(Arrays.toString(copia));

        sc.close();
    }
}
