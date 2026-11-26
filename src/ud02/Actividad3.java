package ud02;
import java.util.Scanner;

public class Actividad3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Escriba un número para una operación");
        int n1 = entrada.nextInt();
        System.out.println("Escriba un segundo número para una operación");
        int n2 = entrada.nextInt();
        System.out.println("Escriba la operación a realizar (+, -, * o /)");
        char operacion = entrada.next().charAt(0);

        char suma = '+';
        char resta = '-';
        char mult = '*';
        char div = '/';

        if (operacion == suma) {
            System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));
        } else if (operacion == resta) {
            System.out.println(n1 + " - " + n2 + " = " + (n1 - n2));
        } else if (operacion == mult) {
            System.out.println(n1 + " * " + n2 + " = " + (n1 * n2));
        } else if (operacion == div && n2 != 0) {
            System.out.println(n1 + " / " + n2 + " = " + (n1 / n2));
        } else if (operacion == div && n2 == 0) {
            System.out.println("No se puede dividir entre cero.");
        }

        entrada.close();
    }
}
