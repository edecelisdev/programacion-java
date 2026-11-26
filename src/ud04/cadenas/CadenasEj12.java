package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String cad = sc.nextLine();
        int longitud = cad.length();

        char c = sc.next().charAt(0);
        String conv = c + "";

        String reemplazo = conv.repeat(longitud);
        System.out.println(reemplazo);

        sc.close();
    }
}
