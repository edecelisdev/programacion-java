package ud02;
import java.util.Scanner;

public class EjemploDoWhile {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int num, intentos = 0;

        do {
            System.out.println("Introduce un número mayor que 100: ");
            num = teclado.nextInt();
            intentos++;
        } while (num <= 100);

        System.out.println("Número introducido: " + num + " en " + intentos + " intento(s).");

        teclado.close();
    }
}
