package ud02;
import java.util.Scanner;

public class Actividad1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduzca el dividendo de una división: ");
        int n1 = entrada.nextInt();
        System.out.println("Introduzca el divisor de una división: ");
        int n2 = entrada.nextInt();

        if (n2 == 0) {
            System.out.println("Error, no se puede dividir por cero");
        } else {
            System.out.println("El resultado de la división es " + n1 / n2);
        }

        entrada.close();
}
}
