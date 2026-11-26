package ud06;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Ejercicio6 {
public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Set<String> diccionario = new HashSet<>();

        System.out.println("Introduzca palabras del diccionario (escribe 'fin' para terminar):");

        while (true) {
            String palabra = scanner.nextLine().toLowerCase();
            if (palabra.equals("fin")) {
                break;
            }
            diccionario.add(palabra);
        }

        Set<String> palabrasFrase = new HashSet<>();

        System.out.println("\nIngrese una frase corta:");
        String frase = scanner.nextLine().toLowerCase();

        String[] palabras = frase.split(" ");

        for (String p : palabras) {
            palabrasFrase.add(p);
        }

        System.out.println("\nPalabras que NO están en el diccionario:");

        boolean hayErrores = false;
        for (String p : palabrasFrase) {
            if (!diccionario.contains(p)) {
                System.out.println("- " + p);
                hayErrores = true;
            }
        }

        if (!hayErrores) {
            System.out.println("No se encontraron errores de ortografía.");
        }

        scanner.close();
    }
}
