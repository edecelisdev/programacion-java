package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cadena = sc.nextLine();

        String subcadena = sc.nextLine();

        if (subcadena.startsWith(cadena)) {
            System.out.println("Las dos cadenas empiezan igual");
        } else {
            System.out.println("Las dos cadenas no empiezan igual");
        }

        sc.close();
    }
}
