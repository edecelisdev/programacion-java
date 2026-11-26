package ud04.arrays;

public class PruebaMatriz {
    public static void main(String[] args) {
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
        };

        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[0].length; col++) {
                int valor = matriz[fila][col];
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
}
