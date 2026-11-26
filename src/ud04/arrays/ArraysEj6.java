package ud04.arrays;

import java.util.Arrays;
import java.util.Random;

public class ArraysEj6 {
    public static void main(String[] args) {
        Random rd = new Random();

        int vector[] = new int[5];
        int lideres[] = new int[vector.length];

        for (int i = 0; i < vector.length; i++) 
            vector[i] = rd.nextInt(10) + 1;


        int mayor = 0;
        int j = 0;

        for (int i = vector.length - 1; i >= 0; i--) {
            if (vector[i] > mayor){
                mayor = vector[i];
                lideres [j] = vector[i];
                j++;
            } 
        }

        System.out.println("Array original: " + Arrays.toString(vector));
        System.out.println("Array de líderes: " + Arrays.toString(lideres));
    }
}
