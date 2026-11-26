package ud04.arrays;

import java.util.Random;
import java.util.Scanner;

public class MatricesEj3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        System.out.println("Introduzca la cantidad de filas: ");
        int f = sc.nextInt();
        System.out.println("Introduzca la cantidad de columnas: ");
        int c = sc.nextInt();

        int[][] original = new int[f][c];
        int[][] traspuesta = new int[c][f];

        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[0].length; j++) {
                original[i][j] = rd.nextInt(10);
            }    
        }

        for (int i = 0; i < traspuesta.length; i++) {
            for (int j = 0; j < traspuesta[0].length; j++) {
                traspuesta[i][j] = original[j][i];
            }    
        }
        System.out.println("Original: ");
        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[0].length; j++)
                System.out.print(original[i][j] + " ");
            System.out.println();
        }
        System.out.println("Traspuesta: ");
        for (int i = 0; i < traspuesta.length; i++) {
            for (int j = 0; j < traspuesta[0].length; j++)
                System.out.print(traspuesta[i][j] + " ");
            System.out.println();
        }

        sc.close();
    }
}
