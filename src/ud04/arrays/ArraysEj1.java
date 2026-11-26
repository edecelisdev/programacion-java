package ud04.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysEj1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] negativos = new int[10];

        System.out.println("Introduce 10 números negativos: ");

        for (int i = 0; i < negativos.length; i++) {
            int num = sc.nextInt();
                if (num >= 0) {
                    System.out.println("Debes introducir números negativos");
                    i -= 1;
                } else {
                    negativos[i] = num;
                }
        }

        System.out.println(Arrays.toString(negativos));
        sc.close();
    }
}
