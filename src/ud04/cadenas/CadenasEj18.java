package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useDelimiter("/|\n");

        String dia = sc.next();
        String mes = sc.next();
        String anio = sc.next();

        System.out.println("Día: " + dia + ", Mes: " + mes + ", Año: " + anio);
        sc.close();
    }
}
