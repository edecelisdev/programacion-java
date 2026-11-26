package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        int longitud = cad.length();
        char carConv = 0;
        String res = "";

        for (int i = 0; i < longitud; i++) {
            char car = cad.charAt(i);

            if (car >= 'a' && car <= 'z') {
                int conv = (int) car - 32;
                carConv = (char) conv;
            } else {
                carConv = car;
            }

            res += carConv;
        }

        System.out.println(res);
        sc.close();
    }
}
