package retos;

import java.util.Scanner;

public class GorroneandoHelado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] porciones = new int[n];
            long[] prefix = new long[n];
            for (int i = 0; i < n; i++)
                porciones[i] = sc.nextInt();

            prefix[0] = porciones[0];
            for (int i = 1; i < prefix.length; i++) {
                prefix[i] = prefix[i - 1] + porciones[i];
            }

            long med = prefix[n - 1] / n;

            long l = 0;
            long r = med - 1;
            long max = 0;
            long min = Integer.MAX_VALUE;
            while (r < prefix.length) {
                long x = l == 0 ? prefix[(int) r] : prefix[(int) r] - prefix[(int) l - 1];
                max = x > max ? x : max;
                min = x < min ? x : min;
                r += med;
                l += med;
            }

            System.out.println(max - min);
        }
    }
}
