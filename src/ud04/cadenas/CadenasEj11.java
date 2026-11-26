package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();

        String may = cad.toUpperCase();
        String min = cad.toLowerCase();

        System.out.println(may);
        System.out.println(min);

        sc.close();
    }
}
