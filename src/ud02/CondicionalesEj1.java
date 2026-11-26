package ud02;
import java.util.Scanner;

public class CondicionalesEj1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el primer número entero: ");
        int n1 = sc.nextInt();
        System.out.println("Introduzca el segundo número entero: ");
        int n2 = sc.nextInt();

        if (n1 > n2) {
            System.out.println("El primer número es mayor que el segundo");
        } else {
            System.out.println("El primer número no es mayor que el segundo");
        }

        sc.close();
    }
}
