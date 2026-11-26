package ud01;
import java.util.Scanner;

public class Tema1Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Escribe el número de payasos vendidos en el último pedido:");
        int numeroPayasos = entrada.nextInt();
        System.out.println("Escribe el número de muñecas vendidas en el último pedido:");
        int numeroMunecas = entrada.nextInt();
        
        int pesoPayasos = 112 * numeroPayasos;
        int pesoMuneca = 75 * numeroMunecas;
        int pesoTotal = pesoPayasos + pesoMuneca;
        
        System.out.println("El peso total del paquete enviado será de " + pesoTotal + " gramos.");
        entrada.close();
    }
}
