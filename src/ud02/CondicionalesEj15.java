package ud02;
import java.util.Scanner;

public class CondicionalesEj15 {

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

    System.out.print("Ingrese el precio inicial por kilo: ");
    double precioInicial = sc.nextDouble();

    System.out.print("Ingrese el tipo de uva (A o B): ");
    char tipo = sc.next().toUpperCase().charAt(0);

    System.out.print("Ingrese el tamaño de la uva (1 o 2): ");
    int tamano = sc.nextInt();

    System.out.print("Ingrese la cantidad de kilos entregados: ");
    double kilos = sc.nextDouble();

    double precioFinal = precioInicial;

    if (tipo == 'A') {
        if (tamano == 1) {
            precioFinal += 0.20;
        } else if (tamano == 2) {
            precioFinal += 0.30;
        }
    } else if (tipo == 'B') {
        if (tamano == 1) {
            precioFinal -= 0.30;
        } else if (tamano == 2) {
            precioFinal -= 0.50;
        }
    } else {
        System.out.println("Tipo de uva inválido.");
    }

    double ganancia = precioFinal * kilos;

    System.out.println("El precio final por kilo es: " + precioFinal);
    System.out.println("La ganancia total del productor es: " + ganancia);

    sc.close();
}
}
