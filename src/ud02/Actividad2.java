package ud02;
import java.util.Scanner;

public class Actividad2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduzca su edad: ");
        int edad = entrada.nextInt();

        if (edad <18) {
            System.out.println("Usted es menor de edad");
        } else {
            System.out.println("Usted es mayor de edad");
        }

        System.out.println("¡Hasta la próxima!");

        entrada.close();
    }
}
