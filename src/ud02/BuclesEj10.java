package ud02;

import java.util.Scanner;

public class BuclesEj10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int suma = 0;

        for (int i = 1; i <= 12; i++) {
            System.out.println("Introduzca el dinero ahorrado en el mes " + i);
            int ahorro = sc.nextInt();
            suma = suma + ahorro;
            System.out.println("Lleva ahorrado " + suma + " euros");
        }

        sc.close();
    }
}
