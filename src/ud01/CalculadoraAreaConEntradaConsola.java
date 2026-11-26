package ud01;
import java.util.Scanner; // Scanner está en el paquete java.util

public class CalculadoraAreaConEntradaConsola {
    public static void main (String[] args) {
        // Crear un objeto Scanner
        Scanner entrada = new Scanner(System.in);

        // Pedir al usuario que introduzca un radio
        System.out.println("Introduce un número para el radio: ");
        double radio = entrada.nextDouble();

        // Calcular el área
        double area = radio * radio * 3.14159;

        // Mostrar resultados
        System.out.println("El área del círculo del rario " + radio + " es " + area);
        entrada.close();
    }
}
