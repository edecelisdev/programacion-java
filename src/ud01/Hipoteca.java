package ud01;
import java.util.Scanner;

public class Hipoteca {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);

        // Obtener valores del usuario
        System.out.println("Este programa calcula los pagos de la hipoteca.");
        System.out.println("Monto del préstamo: ");
        double prestamo = consola.nextDouble();
        System.out.println("Número de años: ");
        int años = consola.nextInt();
        System.out.println("Tasa de interés (%):");
        double tasa = consola.nextDouble();
        System.out.println();

        // Calcular número total de pagos y tasa mensual
        int n = 12 * años; // Total de pagos
        double c = tasa / 12.0 / 100; // Interés mensual

        // Calcular pago mensual usando la fórmula de hipoteca
        double pago = prestamo * c * Math.pow(1 + c, n) / (Math.pow(1 + c, n) - 1);

        // Mostrar resultado
        System.out.println("Pago mensual = " + pago);
        consola.close();
    }
}
