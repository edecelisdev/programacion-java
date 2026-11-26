package ud02;
import java.util.Scanner;

public class BuclesEj3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0, pos = 0, neg = 0, cero = 0;

        System.out.println("Indique la cantidad de números a introducir: ");
        int veces = sc.nextInt();

        do {
            System.out.println("Introduzca números: ");
            int num = sc.nextInt();
            if (num > 0) {
                pos = pos + 1;
            } else if (num < 0) {
                neg = neg + 1;
            } else {
                cero = cero + 1;
            }
            contador++;
        } while (contador < veces);

        System.out.println("Se han introducido " + pos + " números positivos, " + neg + " negativos y " + cero + " ceros.");
        
        sc.close();
    }
}
