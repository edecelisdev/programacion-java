package ud01;
import java.util.Scanner;

public class Tema1Ejercicio13 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduce el carácter A: ");
        char letra1 = entrada.nextLine().charAt(0);
        System.out.println("Introduzca el carácter B: ");
        char letra2 = entrada.nextLine().charAt(0);
        System.out.println("Introduzca en carácter C: ");
        char letra3 = entrada.nextLine().charAt(0);

        char auxiliar = letra1;

        letra1 = letra3;
        letra3 = letra2;
        letra2 = auxiliar;

        System.out.println("Después del cambio: A = " + letra1 + ", B = " + letra2 + ", C = " + letra3);

        entrada.close();
    }
}
