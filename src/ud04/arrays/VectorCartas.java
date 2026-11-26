package ud04.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class VectorCartas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Carta[] vectorCartas = new Carta[5];

        for (int i = 0; i < vectorCartas.length; i++) {
            System.out.println("Introduzca el valor de una carta: ");
            int valor = sc.nextInt();
            sc.nextLine();
            System.out.println("Introduce el palo de la cara: ");
            String palo = sc.nextLine();

            Carta carta = new Carta(palo, valor);
            vectorCartas[i] = carta;
        }

        System.out.println("Cartas del vector: " + Arrays.toString(vectorCartas));

        Carta cartaMayor = vectorCartas[0];
        Carta cartaMenor = vectorCartas[0];
        for (int k = 1; k < vectorCartas.length; k++) {
            Carta cartaActual = vectorCartas[k];
            if (cartaActual.getValor() > cartaMayor.getValor()) {
                cartaMayor = cartaActual;
            }
            if (cartaActual.getValor() < cartaMenor.getValor()) {
                cartaMenor = cartaActual;
            }
        }

        System.out.println("La carta con el valor más alto es " + cartaMayor.toString());
        System.out.println("La carta con el valor más bajo es " + cartaMenor.toString());
        sc.close();
    }
}
