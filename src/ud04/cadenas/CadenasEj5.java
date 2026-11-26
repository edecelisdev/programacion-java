package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        int longitud = cad.length();
        int dig = 0;
        int let = 0;

        for (int i = 0; i < longitud; i++) {
            char car = cad.charAt(i);

            if (car >= '0' && car <= '9') {
                dig++;
            } else if (car >= 'A' && car <= 'Z' || car >= 'a' && car <= 'z') {
                let++;
            }
        }

        System.out.println("La cadena tiene " + dig + " dígitos y " + let + " letras");

        sc.close();
    }
}
