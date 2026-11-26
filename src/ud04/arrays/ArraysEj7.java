package ud04.arrays;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class ArraysEj7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        System.out.println("Introduzca el límite inferior: ");
        int inferior = sc.nextInt();
        System.out.println("Introduzca el límite superior: ");
        int superior = sc.nextInt();
        System.out.println("Introduzca la longitud del vector:");
        int cantidad = sc.nextInt();

        int[] vector = new int[cantidad];
        int[] ordenado;

        for (int i = 0; i < vector.length; i++) {
            vector[i] = rd.nextInt(superior - inferior) + inferior;
        }

        ordenado = Arrays.copyOf(vector, cantidad);
        Arrays.sort(ordenado);

        System.out.println("Original: " + Arrays.toString(vector));
        System.out.println("Ordenado: " + Arrays.toString(ordenado));
        sc.close();

    }
}
