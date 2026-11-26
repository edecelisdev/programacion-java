package ud02;
import java.util.Scanner;

public class CondicionalesEj13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca un año: ");
        int anio = sc.nextInt();

        if (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)) {
            System.out.println("El año es bisiesto.");
        } else {
            System.out.println("El año no es bisiesto.");
        }

        sc.close();
    }
}
