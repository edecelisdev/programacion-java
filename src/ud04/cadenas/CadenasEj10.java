package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        char a = sc.next().charAt(0);
        char b = sc.next().charAt(0);

        String reemplazo = cad.replace(a, b);
        System.out.println(reemplazo);

        sc.close();
    }
}
