package ud02;
import java.util.Scanner;

public class BuclesEj1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int prod = 1;

        System.out.println("Introduzca un número: ");
        int num = sc.nextInt();

        for (int i = 1; i <= num; i++) {
            prod = prod * i;
        }
        
        System.out.println("El factorial de " + num + " es " + prod);

        sc.close();
    }
}
