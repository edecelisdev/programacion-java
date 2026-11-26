package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.next();
        char letra = sc.next().charAt(0);
        int veces = sc.nextInt();
        int longitud = cad.length();
        int vecesCorrectas = 0;
        boolean correcto = false;

        for (int i = 0; i < longitud; i++) {
            char c = cad.charAt(i);

            if (c == letra) {
                vecesCorrectas++;
            }
        }

        if (veces <= vecesCorrectas) {
            correcto = true;
        }

        System.out.println(correcto + ", '" + letra + "' está en " + cad + " " + vecesCorrectas + " veces");
        sc.close();
    }
}
