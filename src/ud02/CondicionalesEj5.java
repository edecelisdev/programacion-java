package ud02;
import java.util.Scanner;

public class CondicionalesEj5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca un número");
        double num = sc.nextDouble();

        double resto2 = num % 2;
        double resto5 = num % 5;
        

        if (resto5 != 0 && resto2 == 0 && num != 0) {
            System.out.println("El número es múltiplo de 2");
        } else if (resto2 != 0 && resto5 == 0 && num != 0) {
            System.out.println("El número es múltiplo de 5");
        } else if (resto5 == 0 && resto2 == 0 && num != 0) {
            System.out.println("El número es múltiplo de 2 y 5");
        } else {
            System.out.println("El número no es múltiplo de 2 o 5");
        }
        sc.close();
    }
}
