package ud01;
import java.util.Scanner;

public class Tema1Ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Escriba un número decimal:");
        double numero = entrada.nextDouble();

        int entero = (int) numero;
        double decimal = numero - entero;

        System.out.println("La parte entera del número es " + entero + " y la parte decimal es " + decimal);
        entrada.close();
    }
}
