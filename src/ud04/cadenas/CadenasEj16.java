package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cad = sc.nextLine();

        int arroba = cad.indexOf('@');

        String nombre = cad.substring(0, arroba + 1);
        String dominio = "fernandoaguilar.es";

        String correo = nombre + dominio;
        System.out.println(correo);
        sc.close();
    }
}
