package ud04.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class VectorEnteros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el tamaño de un array:");
        int tamanio = sc.nextInt();

        int[] array = new int[tamanio];

        for (int i = 0; i < tamanio; i++) {
            System.out.println("Ingrese el dato número " + (i + 1) + ": ");
            array[i] = sc.nextInt();
        }
        
        Arrays.sort(array);
        System.out.println("Elemento mayor: " + array[tamanio - 1]);
        System.out.println("Elemento menor: " + array[0]);

        sc.close();
    }
}
