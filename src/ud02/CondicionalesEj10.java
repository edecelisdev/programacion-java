package ud02;
import java.util.Scanner;

public class CondicionalesEj10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("introduzca la nota: ");
        int nota = sc.nextInt();
        System.out.println("Introduzca la edad: ");
        int edad = sc.nextInt();
        System.out.println("Introduzca su género (M/F)");
        char sexo = sc.next().charAt(0);

        if (nota >= 5 && edad >= 18 && sexo == 'F') {
            System.out.println("ACEPTADA");
        } else if (nota >=5 && edad >= 18 && sexo == 'M') {
            System.out.println("POSIBLE");
        } else {
            System.out.println("NO ACEPTADA");
        }

        sc.close();
    }
}
