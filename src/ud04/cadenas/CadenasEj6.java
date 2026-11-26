package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        int longitud = cad.length();
        int may = 0;
        int min = 0;

        for (int i = 0; i < longitud; i++) {
            char car = cad.charAt(i);

            if (car >= 'a' && car <= 'z') {
                min++;
            } else if (car >= 'A' && car <= 'Z') {
                may++;
            }
        }

        System.out.println("Mayúsculas: " + may);
        System.out.println("Minúsculas: " + min);

        sc.close();
    }
}
