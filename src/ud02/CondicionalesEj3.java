package ud02;
import java.util.Scanner;

public class CondicionalesEj3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca un número: ");
        int num = sc.nextInt();
        int resto = num / 2;

        if (resto == 0) {
            System.out.println("El número es par");
        } else {
            System.out.println("El número es impar");
        }

        sc.close();
    }
}
