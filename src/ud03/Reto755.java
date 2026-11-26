package ud03;

import java.math.BigInteger;
import java.util.Scanner;

public class Reto755 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            int alt = sc.nextInt();
            int anch = sc.nextInt();

            BigInteger ancho = BigInteger.valueOf(anch);
            BigInteger alto = BigInteger.valueOf(alt);
            
            BigInteger area = ancho.multiply(alto);
            BigInteger gcd = ancho.gcd(alto);

            BigInteger cuadrado = gcd.multiply(gcd);
            BigInteger parcelas = area.divide(cuadrado);
            System.out.println(parcelas);
        }
        sc.close();
    }
}

