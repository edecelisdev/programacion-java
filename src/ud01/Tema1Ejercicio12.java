package ud01;
import java.util.Scanner;

public class Tema1Ejercicio12 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduzca un número \"n1\":");
        double n1 = entrada.nextDouble();
        System.out.println("Introduzca otro número \"n2\":");
        double n2 = entrada.nextDouble();

        double numero1 = n1;
        n1 = n2;
        n2 = numero1;

        System.out.println("Se han intercambiado los valores de ambos números.");
        System.out.println("Valor nuevo del número \"n1\": " + n1);
        System.out.println("Valor nuevo del número \"n2\": " + n2);
        entrada.close();
    }
}
