package ud02;

import java.util.Scanner;

public class BuclesEj8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double resultado = 1;

        System.out.println("Introduzca la base: ");
        double base = sc.nextDouble();
        System.out.println("Introduzca el exponente: ");
        int exponente = sc.nextInt();

        if (exponente >= 0) {  
            for(int i = 1; i <= exponente; i++) {
                resultado = resultado * base;
                }
        }

        System.out.println(resultado);

        sc.close();
    }
}
