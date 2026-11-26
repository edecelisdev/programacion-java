package ud02;
import java.util.Scanner;

public class Actividad10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número entero positivo: ");
        int num = sc.nextInt();

        for (int impar = 1; impar < num; impar+=2) {
            System.out.println(impar);
        }

        if (num % 2 == 1) {
            System.out.println(num);
        }

        sc.close();
    }
}
