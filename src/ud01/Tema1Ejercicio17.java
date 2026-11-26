package ud01;
import java.util.Scanner;

public class Tema1Ejercicio17 {
    public static void main(String[] args) {
       Scanner entrada = new Scanner(System.in);

       System.out.println("Escriba un entero de dos cifras: ");
       int n = entrada.nextInt();

       int decenas = n / 10;

       int unidades = n % 10;

       int numeroInvertido = unidades * 10 + decenas;

       System.out.println("El número invertido es " + numeroInvertido);
       entrada.close();
    }
}
