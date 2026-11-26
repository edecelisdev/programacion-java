package ud04.arrays;

import java.util.Scanner;

public class MatricesEj1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int l = sc.nextInt();

        int[][] matriz = new int[l][l];

        for (int i = 0; i < matriz.length; i++) {
            matriz[i][i] = 1;
        }

        System.out.println("Matriz cuadrática de longitud " + l + ": ");

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
