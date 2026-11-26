package ud04.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysEj5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vector = new int[10];

        for (int i = 0; i < 5; i++) {
            System.out.println("Introduzca un entero positivo: ");
            int numero = sc.nextInt();
            System.out.println("Introduzca su posición en el vector de 10 espacios: ");
            int pos = sc.nextInt();

            if (numero < 0 || pos < 0 && pos > 9 || vector[pos] != 0) {
                System.out.println("Error. No introduzcas números negativos/posiciones ocupadas.");
                i -= 1;
            } else {
                vector[pos] = numero;
            }
        }

        System.out.println(Arrays.toString(vector));
        sc.close();
    }
}
