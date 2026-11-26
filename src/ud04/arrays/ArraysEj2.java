package ud04.arrays;

import java.util.Arrays;
import java.util.Random;

public class ArraysEj2 {
    public static void main(String[] args) {
        Random rd = new Random();

        int[] enteros = new int[10];
        int suma = 0;
        int producto = 1;

        for (int i = 0; i < enteros.length; i++) {
            enteros[i] = rd.nextInt(10) + 1;
            suma += enteros[i];
            producto *= enteros[i];
        }

        System.out.println(Arrays.toString(enteros));
        System.out.println("Suma: " + suma);
        System.out.println("Producto: " + producto);
    }
}
