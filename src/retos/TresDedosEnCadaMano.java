package retos;

import java.util.Scanner;

public class TresDedosEnCadaMano {

    public static String baseSeis(int n) {

        if (n / 6 == 0) 
            return n % 6 + "";

        return baseSeis(n / 6) + n % 6;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            int n = sc.nextInt();

            System.out.println(baseSeis(n));
        }
        sc.close();
    }
}
