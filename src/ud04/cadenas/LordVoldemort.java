package ud04.cadenas;

import java.util.Scanner;

public class LordVoldemort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < casos; i++) {
            boolean anagrama = true;
            String frase1 = sc.nextLine();
            String frase2 = sc.nextLine();

            frase1 = frase1.replaceAll(" ", "");
            frase2 = frase2.replaceAll(" ", "");

            int longitud1= frase1.length();
            int longitud2 = frase2.length();

            if (longitud1 != longitud2) {
                anagrama = false;
            }

            for (int x = 0; x < longitud1; x++) {
                char c = frase1.charAt(x);

                int indice = frase2.indexOf(c);

                if (indice == -1) {
                    anagrama = false;
                    break;
                } else {
                    frase2 = frase2.replaceFirst(c + "", "");
                }
            }

            System.out.println(anagrama ? "SI" : "NO");
        }

        sc.close();
    }
}