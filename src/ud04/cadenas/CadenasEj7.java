package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        String[] dividido = cad.split(" ");
        System.out.println("Palabras: " + dividido.length);

        sc.close();
    }
}
