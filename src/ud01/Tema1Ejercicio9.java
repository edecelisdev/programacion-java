package ud01;
import java.util.Scanner;

public class Tema1Ejercicio9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Escriba el primer número entero:");
        int numero1 = entrada.nextInt();
        System.out.println("Escriba el segundo número entero:");
        int numero2 = entrada.nextInt();
        System.out.println("Escriba el tercer número entero");
        int numero3 = entrada.nextInt();
        System.out.println("Escriba el cuarto número entero:");
        int numero4 = entrada.nextInt();

        int producto = numero1 * numero2 * numero3 * numero4;
        int suma = numero1 + numero2 + numero3 + numero4;
        double media = (double) (suma) / 4;

        System.out.println("El producto de los cuatro número es " + producto + ", su suma es " + suma + " y la media es " + media);
        entrada.close();
    }
}
