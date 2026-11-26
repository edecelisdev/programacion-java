package ud01;
import java.util.Scanner;

public class Tema1Ejercicio11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduzca los grados Celsius a convertir en Fahrenheit:");
        double celsius = entrada.nextDouble();
        double celsiusFahrenheit = (celsius * 1.8) + 32;
        System.out.println("La temperatura en grados Fahrenheit es " + celsiusFahrenheit);

        System.out.println("Introduzca los grados Fahrenheit a convertir en Celsius:");
        double fahrenheit = entrada.nextDouble();
        double fahrenheitCelsius = (fahrenheit - 32) / 1.8;
        System.out.println("La temperatura en grados Celsius es " + fahrenheitCelsius);
        
        entrada.close();
    }
}
