package retos;

import java.util.Scanner;

public class La1314 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int casos = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < casos; i++) {
            String llave = sc.nextLine();
            String[] calibres = llave.split("-");

            int c1 = Integer.parseInt(calibres[0]);
            int c2 = Integer.parseInt(calibres[1]);
            int menor = c1 < c2 ? c1 : c2;
            int mayor = menor == c1 ? c2 : c1;

            System.out.println(menor % 2 == 0 && menor + 1 == mayor ? "SI" : "NO");
        }
        sc.close();
    }
}
