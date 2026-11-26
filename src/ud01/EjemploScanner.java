package ud01;
import java.util.Scanner;

public class EjemploScanner {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Usando next()
        System.out.println("Introduce una palabra: ");
        String palabra = entrada.next(); // Lee solo hasta el primer espacio
        System.out.println("Palabra leída: " + palabra);

        entrada.nextLine(); // Limpiar el buffer

        // Usando nextLine()
        System.out.println("Introduce una frase: ");
        String frase = entrada.nextLine(); // Lee toda la línea
        System.out.println("Frase leída: " + frase);
        entrada.close();
    }
}
