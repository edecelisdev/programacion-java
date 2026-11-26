package ud02;
import java.util.Scanner;

public class BuclesEj4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char letra;
        do {
            System.out.println("Introduce letras. ");
            letra = sc.next().charAt(0);
            if (letra == 'A' || letra == 'E' || letra == 'I' || letra == 'O' || letra == 'U') {
                System.out.println("VOCAL");
            } else {
                System.out.println("NO VOCAL");
            }
        } while (letra != ' ');

        sc.close();
    }
}
