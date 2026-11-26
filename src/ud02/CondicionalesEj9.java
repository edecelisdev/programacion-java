package ud02;
import java.util.Scanner;

public class CondicionalesEj9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca la base de una potencia: ");
        int base = sc.nextInt();
        System.out.println("Introduce el exponente: ");
        int exponente = sc.nextInt();

        if (exponente > 0) {
            System.out.println(base + " elevado a " + exponente + " es igual a " + Math.pow(base, exponente));
        } else if (exponente == 0) {
            System.out.println(base + " elevado a " + exponente + " es igual a 1");
        } else if (exponente < 0) {
            System.out.println(base + " elevado a " + exponente + " es igual a " + Math.pow(base, exponente));
        }

        sc.close();
    }
}
