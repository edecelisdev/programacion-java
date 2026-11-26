package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String dni = sc.next();
        int longitud = dni.length();

        String numCad = dni.substring(0, longitud - 1);
        int num = Integer.parseInt(numCad);
        int div = num % 23;

        char letra = dni.charAt(longitud - 1);
        String letrasDni = "TRWAGMYFPDXBNJZSQVHLCKE";
        char letraCorrecta = letrasDni.charAt(div);

        if (letraCorrecta == letra) {
            System.out.println("Válido");
        } else {
            System.out.println("Inválido");
        } 

        sc.close();
    }
}
