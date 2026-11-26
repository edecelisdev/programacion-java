package ud04.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysEj4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] caracteres = new char[10];
        char[] invertido = new char[10];

        System.out.println("Introduzca 10 caracteres:");
        for (int i = 0; i < caracteres.length; i++) {
            caracteres[i] = sc.nextLine().charAt(0);
        }
        
        int j = 0;

        for (int i = caracteres.length - 1; i >= 0; i--) {
            invertido[0 + j] = caracteres[i];
            j++;
        }

        System.out.println("Array invertido: " + Arrays.toString(invertido));

        sc.close();;
    }
}
