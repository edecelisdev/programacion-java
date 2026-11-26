package ud01;
import java.util.Scanner;

public class Tema1Ejercicio4 {
public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

    System.out.println("Escribe un número entero positivo: ");
    int numero = entrada.nextInt();

    int suma = (numero * (numero + 1)) / 2;

    System.out.println("La suma de los primeros " + numero + " números es " + suma);
    entrada.close();
}
}
