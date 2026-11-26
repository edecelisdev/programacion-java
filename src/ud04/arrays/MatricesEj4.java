package ud04.arrays;

import java.util.Random;
import java.util.Scanner;

public class MatricesEj4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        System.out.println("Introduzca la longitud de la matriz cuadrática: ");
        int l = sc.nextInt();

        int[][] original = new int[l][l];
        int[][] diagonalesCero = new int[l][l];

        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[0].length; j++) {
                original[i][j] = rd.nextInt(10);
                diagonalesCero[i][j] = original[i][j];
            }
        }

        // Diagonales cero
        for (int i = 0; i < diagonalesCero.length; i++) {
            for (int j = 0; j < diagonalesCero[0].length; j++) {
                diagonalesCero[i][i] = 0;   // Diagonal principal
                if (i + j == diagonalesCero.length - 1)
                    diagonalesCero[i][j] = 0;   // Diagonal secundaria
            }
        }

        System.out.println("Original: ");
        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[0].length; j++)
                System.out.print(original[i][j] + " ");
            System.out.println();
        }

        System.out.println("Diagonales cero: ");
        for (int i = 0; i < diagonalesCero.length; i++) {
            for (int j = 0; j < diagonalesCero[0].length; j++)
                System.out.print(diagonalesCero[i][j] + " ");
            System.out.println();
        }

        sc.close();
    }
}
