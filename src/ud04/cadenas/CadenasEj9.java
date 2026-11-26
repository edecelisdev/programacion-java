package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        int longitud = cad.length();
        String nuevaCad = "";

        for (int i = 1; i <= longitud; i++) {
            char c = cad.charAt(longitud - i);
            nuevaCad += c;
        }

        System.out.println(nuevaCad);
        sc.close();
    }
}
