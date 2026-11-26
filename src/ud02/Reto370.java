package ud02;

import java.util.Scanner;

public class Reto370 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            int calibre1 = sc.nextInt();
            int calibre2 = sc.nextInt();

            if (calibre1 == 1 && calibre2 == 2)
                System.out.println("hola");
        }

        sc.close();
    }
}
