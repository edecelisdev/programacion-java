package ud02;

import java.util.Scanner;

public class BuclesEj26b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int menor = Integer.MAX_VALUE;
        char respuesta = 's';

        while (respuesta == 's'){
            System.out.println("Introduzca un número:");
            int numero = sc.nextInt();

            if (numero < menor)
                menor = numero;

            System.out.println("¿Desea introducir más números? (s/n)");
            respuesta = sc.next().charAt(0);
        }

        System.out.println("El menor de los números introducidos es " + menor);
        sc.close();
    }
}
