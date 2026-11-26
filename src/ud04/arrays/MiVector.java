package ud04.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MiVector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] array = new int[5];
        int suma = 0;

        for (int i = 0; i < array.length; i++) {
            System.out.println("Introduzca el valor del elemento " + (i + 1) + ": ");
            array[i] = sc.nextInt();
            array [i] *= 3;

            if (array[i] % 2 == 0)
                suma += array[i];
        }

        System.out.println("Array multiplicado por 3: " + Arrays.toString(array));
        System.out.println("Suma de los elementos pares del array: " + suma);
        
        sc.close();
    }
}
