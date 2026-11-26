package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        int longitud = cad.length();
        int suma = 0;
        final int SUMA_TODOS = 2847;
        boolean pangrama = true;
        cad = cad.toLowerCase();

        for (int i = 0; i < longitud; i++) {
            char car = cad.charAt(i);

            if (car >= 'a' && car <= 'z')
            suma += car;

            cad = cad.replace(car, ' ');
        }

        if (suma == SUMA_TODOS)
            System.out.println(pangrama);
        else 
            System.out.println(!pangrama);
        sc.close();
    }
}
