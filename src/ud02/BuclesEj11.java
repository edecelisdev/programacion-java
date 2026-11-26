package ud02;

import java.util.Scanner;

public class BuclesEj11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca las horas trabajadas diariamente:");
        int horas = sc.nextInt();
        System.out.println("Introduzca el sueldo por hora:");
        int sueldo = sc.nextInt();

        int totalHoras = 0, totalSueldo;

        for (int i= 1; i <= 6; i++) {
            totalHoras = totalHoras + horas;
        }

        totalSueldo = sueldo * totalHoras;

        System.out.println("Ha trabajado " + totalHoras + " horas");
        System.out.println("El sueldo recibido es de " + totalSueldo + " euros");

        sc.close();
    }
}
