package retos;

import java.util.Scanner;

public class Reto750 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int dig1 = 1;
        int dig2 = 0;

        do {
            if (num % 10 != 0)
                dig1 *= num % 10;
            else
                dig2++;

            num /= 10;

            if (num == 0 && dig1 > 10)
                num = dig1;

        } while (num != 0);

        System.out.println(dig1 + "" + dig2);
        sc.close();
    }
}
