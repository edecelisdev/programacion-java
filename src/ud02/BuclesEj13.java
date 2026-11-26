package ud02;

import java.util.Scanner;

public class BuclesEj13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el número de trabajadores:");
        int trabajadores = sc.nextInt();
        System.out.println("Introduzca las horas trabajadas diariamente por trabajador:");
        int horas = sc.nextInt();
        System.out.println("Introduzca el sueldo por hora:");
        int sueldo = sc.nextInt();

        int totalHoras = 0, totalSueldo;

        for (int i= 1; i <= 6; i++) {
            totalHoras = totalHoras + horas;
        }

        int totalHorasTodos = totalHoras * trabajadores;
        totalSueldo = sueldo * totalHoras;
        int totalPago = sueldo * totalHorasTodos;

        System.out.println("El sueldo recibido por trabajador es de " + totalSueldo + " euros");
        System.out.println("El total a pagar por la empresa es de " + totalPago + " euros");
        sc.close();
    }
}
