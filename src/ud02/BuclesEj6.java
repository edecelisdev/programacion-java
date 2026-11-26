package ud02;

import java.util.Scanner;

public class BuclesEj6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resultado;

        System.out.println("Introduzca un número: ");
        int num = sc.nextInt();

        System.out.println("La tabla de multiplicar de dicho número es:");

        for (int i = 0; i <= 10; i++) {
            resultado = num * i;
            System.out.println(num + " * " + i + " = " + resultado);
        }
        
        sc.close();
    }
}
