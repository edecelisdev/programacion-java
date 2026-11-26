package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce una cadena: ");
        String cadena = sc.nextLine();

        int longitud = cadena.length();

        for (int x = 0; x < longitud; x++) {
            System.out.println(cadena.charAt(x));
        }

        sc.close();
    }
}
