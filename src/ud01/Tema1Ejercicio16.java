package ud01;
import java.util.Scanner;

public class Tema1Ejercicio16 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduzca una cantidad de minutos:");
        int minutos = entrada.nextInt();

        int horas = minutos / 60;
        int minRestantes = minutos % 60;

        System.out.println(minutos + " minutos son " + horas + " horas y " + minRestantes + " minutos.");

        entrada.close();
    }
}
