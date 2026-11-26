package ud02;

import java.util.Random;
import java.util.Scanner;

public class Juego1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();
        char letra = (char) ('a' + rd.nextInt(14));
        char intento = 0;
        int i;

        System.out.println("He pensado en una letra entre 'a' y 'n'.");
        System.out.println("Tienes como máximo 6 intentos para adivinarla.");

        for (i = 1; i <= 6; i++) {
            System.out.print("Tu intento: ");
            intento = sc.nextLine().charAt(0);

            if (intento < letra) {
                System.out.println("La letra es posterior.");
            } else if (intento > letra) {
                System.out.println("La letra es anterior.");
            } else if (intento == letra) {
                break;
            }
        }

        if (intento != letra) {
            System.out.println("Se te han acabado los intentos. La letra era " + letra);
        } else {
            System.out.println("¡Correcto! La letra era " + letra);
            System.out.println("Has acertado en " + i + " intento(s).");
        }

        sc.close();
    }
}
