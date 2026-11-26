package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        
        cad = cad.replace(" ", "");
        cad = cad.toLowerCase();
        int longitud = cad.length();
        boolean iguales = true;

        for (int i = 1; i <= longitud; i++) {

            char c = cad.charAt(i - 1);

            if (c != cad.charAt(longitud - i)) {
                iguales = false;
                break;
            }
        }

        System.out.println((iguales) ? "True" : "False");
        sc.close();
    }
}
