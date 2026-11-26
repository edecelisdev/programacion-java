package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        char c = sc.next().charAt(0);
        String reemplazo = cad.replace(' ', c);

        System.out.println(reemplazo);
        sc.close();
    }
}
