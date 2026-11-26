package ud02;
import java.util.Scanner;

public class CondicionalesEj12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el lado A: ");
        int A = sc.nextInt();
        System.out.println("Introduzca el lado B: ");
        int B = sc.nextInt();
        System.out.println("Introduzca el lado C: ");
        int C = sc.nextInt();

        if (A + B > C && A + C > B && B + C > A) {
            if (A * A + B * B == C * C || 
                A * A + C * C == B * B || 
                B * B + C * C == A * A) {
                System.out.println("Es un triángulo rectángulo.");
            } else if (A == B && B == C) {
                System.out.println("Es un triángulo equilátero.");
            } else if (A == B || A == C || B == C) {
                System.out.println("Es un triángulo isósceles.");
            } else {
                System.out.println("Es un triángulo escaleno.");
            }

        } else {
            System.out.println("Los lados no forman un triángulo válido.");
        }

        sc.close();
    }
}
