package ud02;
import java.util.Scanner;

public class CondicionalesEj6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el primer número: ");
        int n1 = sc.nextInt();
        System.out.println("Introduzca el segundo número: ");
        int n2 = sc.nextInt();
        System.out.println("Introduzca el tercer número: ");
        int n3 = sc.nextInt();
        System.out.println("Introduzca el cuarto número: ");
        int n4 = sc.nextInt();
        System.out.println("Introduzca el quinto número: ");
        int n5 = sc.nextInt();

        double media = (double) (n1 + n2 + n3 + n4 + n5) / 5;


        System.out.println("La media de los números es " + media);

        if (n1 > media) {
            System.out.println("El número " + n1 + " es mayor que la media");
        }
        if (n2 > media) {
            System.out.println("El número " + n2 + " es mayor que la media");
        }
        if (n3 > media) {
            System.out.println("El número " + n3 + " es mayor que la media");
        }
        if (n4 > media) {
            System.out.println("El número " + n4 + " es mayor que la media");
        }
        if (n5 > media) {
            System.out.println("El número " + n5 + " es mayor que la media");
        }
        sc.close();
    }
}
