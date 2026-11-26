package ud01;
import java.util.Scanner;

public class Tema1Ejercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Esto es una calculadora de IMC. Indroduzca su peso en kilos:");
        double peso = entrada.nextDouble();

        System.out.println("Introduzca su estatura en metros:");
        double altura = entrada.nextDouble();

        double imc = peso / (altura * altura);

        double redondeoImc = Math.round(imc * 100) / 100.0;

        System.out.println("Su IMC es igual a " + redondeoImc);

        entrada.close();
    }
}
