package ud03;

import java.math.BigInteger;
import java.util.Scanner;

public class Reto210 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            String cadena = sc.next();
            int suma = 0;

            int longitud = cadena.length();

            for (int x = 0; x < longitud; x++) {
                char caracter = cadena.charAt(x);
                int numero = (int) caracter;

                suma = suma + numero;
            }

            for (int k = suma - 1; k >= 2; k--) {
                BigInteger resultado = BigInteger.valueOf(k);
                boolean primo = resultado.isProbablePrime(10);
                if (primo) {
                    System.out.println(k);
                    break;
                }

            }
        }

        sc.close();
    }
}
