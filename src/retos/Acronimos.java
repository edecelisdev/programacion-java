package retos;

import java.util.Scanner;

public class Acronimos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < casos; i++) {
            String cadena = sc.nextLine();
            String acronimo = "";
            String[] frase = cadena.split(" ");

            for (String p : frase) {
                char c = p.charAt(0);
                if (c >= 'A' && c <= 'Z')
                    acronimo += c;
            }
            System.out.println(acronimo);
        }

        sc.close();
    }
}
