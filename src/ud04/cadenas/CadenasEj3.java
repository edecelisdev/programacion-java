package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cadena = sc.nextLine();
        int longitud = cadena.length();

        String dosPrimeros = cadena.substring(0, 2);
        System.out.println(dosPrimeros);

        String tresUltimos = cadena.substring(longitud - 3);
        System.out.println(tresUltimos);



        for (int x = 0; x < longitud; x+= 2) {
            System.out.print(cadena.charAt(x));
        }

        System.out.println();

        sc.close();
    }
}
