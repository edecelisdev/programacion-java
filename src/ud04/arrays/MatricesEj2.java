package ud04.arrays;

import java.util.Scanner;

public class MatricesEj2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca la cantidad de filas: ");
        int filas = sc.nextInt();
        System.out.println("Introduzca la cantidad de columnas: ");
        int col = sc.nextInt();

        int[][] matriz = new int[filas][col];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < col; j++) {
                if (i == 0 || i == matriz.length - 1 || j == 0 || j == matriz[0].length - 1)
                    matriz[i][j] = 1;
            }
        }

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
