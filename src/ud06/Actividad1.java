package ud06;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Actividad1 {
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int entrada = 0, suma = 0;
        double media = 0;
        do {
            System.out.println("Escriba un número");
            entrada = sc.nextInt();

            if (entrada != 0) {
                lista.add(entrada);
                suma += entrada;
            }
        } while (entrada != 0);

        int longitud = lista.size();


        media = longitud != 0 ? (double) suma / longitud : 0;
        System.out.println("Números almacenados: " + longitud);
        System.out.println("Suma de los números: " + suma);
        System.out.println("Media de los números: " + media);

        sc.close();
    }
}
