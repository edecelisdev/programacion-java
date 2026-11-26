package ud02;
import java.util.Scanner;

public class CondicionalesEj2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca un número entero: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("El número es positivo");
        } else if (num < 0) {
            System.out.println("El número es negativo");
        } else if (num == 0) {
            System.out.println("El número es 0");
        }

        sc.close();
    }
}
