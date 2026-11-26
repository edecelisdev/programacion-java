package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        char car = sc.next().charAt(0);
        int longitud = cad.length();
        int n = 0;

        for (int i = 0; i < longitud; i++) {
            char resultado = cad.charAt(i);
            if (resultado == car) {
                n++;
            }
        }

        System.out.println("El caracter '" + car + "' aparece " + n + " veces");
        sc.close();
    }
}
