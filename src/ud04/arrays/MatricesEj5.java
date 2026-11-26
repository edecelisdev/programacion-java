package ud04.arrays;

import java.util.Scanner;

public class MatricesEj5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca la longitud de la matriz: ");
        int l = sc.nextInt();

        int[][] cuadrado = new int[l][l];

        System.out.println("Introduzca los datos de la matriz: ");
        for (int i = 0; i < cuadrado.length; i++) {
            for (int j = 0; j < cuadrado[0].length; j++)
                cuadrado[i][j] = sc.nextInt();
        }

        // Comprobación
        boolean cuadradoMagico = true;
        int valor = 0;
        // Lectura por filas y columnas
        for (int i = 0; i < cuadrado.length; i++) {
            int suma1 = 0, suma2 = 0;

            for (int j = 0; j < cuadrado[0].length; j++) {
                suma1 += cuadrado[i][j];
                suma2 += cuadrado[j][i];
            }
        
            if (i == 0)
                valor = suma1;

            if (valor != suma1 || valor != suma2) {
                cuadradoMagico = false;
                break;
            }
        }

        
        // Diagonales
        int suma3 = 0, suma4 = 0;
        for (int i = 0; i < cuadrado.length; i++) {
            suma3 += cuadrado[i][i];              
            suma4 += cuadrado[i][cuadrado.length - 1 - i];
        }

        if (suma3 != valor || suma4 != valor)
            cuadradoMagico = false;

        System.out.println(cuadradoMagico ? "True" : "False");

        sc.close();
    }
}
