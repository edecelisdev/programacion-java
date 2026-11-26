package ud08.ej_excepciones_3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            String[] months = { "January", "February", "March", "April",
                    "May", "June", "July", "August", "September", "October",
                    "November", "December" };
            int[] dom = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

            System.out.println("Introduce un número entre 1 y 12");
            int num = sc.nextInt();

            System.out.println(months[num - 1] + " -> " + dom[num - 1]);
        } catch (InputMismatchException e) {
            System.err.println("El número no es un entero");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("número incorrecto");
        }

        sc.close();
    }
}
