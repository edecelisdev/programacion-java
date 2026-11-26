package ud01;
import java.util.Scanner;

public class Tema1Ejercicio14 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduzca la nota del primer parcial:");
        double parcial1 = entrada.nextDouble();
        System.out.println("Introduzca la nota del segundo parcial:");
        double parcial2 = entrada.nextDouble();
        System.out.println("Introduzca la nota del tercer parcial:");
        double parcial3 = entrada.nextDouble();

        System.out.println("Introduzca la nota del examen final:");
        double exFinal = entrada.nextDouble();

        System.out.println("Introduzca la nota del trabajo final:");
        double trabFinal = entrada.nextDouble();

        double mediaParcial = (parcial1 + parcial2 + parcial3) / 3;
        double porcParcial = mediaParcial * 0.55;
        double porcExFinal = exFinal * 0.3;
        double porcTrabFinal = trabFinal * 0.15;

        double notaFinal = porcExFinal + porcParcial + porcTrabFinal;

        System.out.println("La nota final del alumno es " + notaFinal);
        entrada.close();
    }
}
