package retos;

import java.math.BigInteger;
import java.util.Scanner;

public class CuadradosImperfectos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String cadena = sc.nextLine();
            BigInteger num = new BigInteger(cadena);
            String hex = num.toString(16);

            char c = hex.charAt(hex.length() - 1);

            if (c == '0' || c == '1' || c == '4' || c == '9')
                System.out.println("NO SE");
            else
                System.out.println("IMPERFECTO");

        }
        sc.close();
    }
}
