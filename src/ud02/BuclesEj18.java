package ud02;

import java.util.Scanner;

public class BuclesEj18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cuántos números primos quieres?");
        int n = sc.nextInt();

        int contador = 0;
        int numero = 2;

        while (contador < n) {
            boolean esPrimo = true;
            for (int i = 2; i * i <= numero; i++) {
                if (numero % i == 0) {
                    esPrimo = false;
                    break;
                }
            }

            if (esPrimo) {
                System.out.println("primo: " + numero);
                contador++;
                }
            numero++;
        }
        sc.close();
    }
}
