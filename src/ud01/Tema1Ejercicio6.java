package ud01;
import java.util.Scanner;

public class Tema1Ejercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduzca un número entero:");
        int uno = entrada.nextInt();

        System.out.println("Introduzca otro número:");
        int dos = entrada.nextInt();

        int cociente = uno / dos;
        int resto = uno % dos;

        System.out.println("El cociente de la división de " + uno + " y " + dos + " es " + cociente + ", y el resto es " + resto);
        entrada.close();
    }
}
