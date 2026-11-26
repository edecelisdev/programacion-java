package ud02;
import java.util.Scanner;

public class CondicionalesEj4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el dividendo de una división: ");
        int n1 = sc.nextInt();
        System.out.println("Introduzca el divisor de la división: ");
        int n2 = sc.nextInt();

        if (n2 == 0) {
            System.out.println("No se puede dividir entre 0.");
        } else {
            System.out.println("El resultado de la división es " + n1 / n2);
        }

        sc.close();
    }
}
