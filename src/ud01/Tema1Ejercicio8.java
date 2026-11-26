package ud01;
import java.util.Scanner;

public class Tema1Ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Escriba el número de barras vendidas que no son del día:");
        int numeroBarraNoFresca = entrada.nextInt();

        final double BARRA_FRESCA = 3.49;
        final double DESCUENTO = BARRA_FRESCA * 0.6;
        double barraNoFresca = BARRA_FRESCA - DESCUENTO;
        double costeFinal = barraNoFresca * numeroBarraNoFresca;

        System.out.println("El precio de una barra de pan fresca es de " + BARRA_FRESCA + " euros.");
        System.out.println("El descuento que se le hace por no ser fresca es del 60%, es decir, " + DESCUENTO + " euros.");
        System.out.println("El coste final total de las barras no frescas es de " + costeFinal + " euros.");
        entrada.close();
    }
}
