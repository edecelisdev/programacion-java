package ud02;

import java.util.Random;
import java.util.Scanner;

public class ExamenPasado1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd1 = new Random();
        Random rd2 = new Random();

        int dinero = 5000;
        char salir = 0;

        System.out.println("En este juego de dados tradicional japonés, el croupier, sentado en el suelo,");
        System.out.println("lanza dos dados en un cubilete de bambú. El jugador debe adivinar si los");
        System.out.println("dados suman un número par (cho) o imprar (han).");
        
        while (dinero > 0 && salir != 's') {
            System.out.println("Tienes " + dinero + " euros. ¿Cuánto apuestas?");
            int apuesta = sc.nextInt();
            int TASAS = apuesta * 10 / 100;

            if (apuesta > dinero) {
                System.out.println("No puedes apostar más de lo que tienes.");
                continue;
            }

            System.out.println("El croupier hace girar el cubilete y se oye el traqueteo de los dados.");
            System.out.println("Es croupier golpea el cubilete contra el suelo, todavía cubriendo los dados y pide tu apuesta.");

            System.out.println("¿CHO (a) o HAN (b)?");
            char chohan = sc.next().charAt(0);

            System.out.println("El crupier levanta el cubilete para revelar:");
            int dado1 = rd1.nextInt(6) + 1;
            int dado2 = rd2.nextInt(6) + 1;

            int suma = dado1 + dado2;

            switch (dado1) {
                case 1: System.out.print("ICHI (1) - "); break;
                case 2: System.out.print("NI (2) - "); break;
                case 3: System.out.print("SAN (3) - "); break;
                case 4: System.out.print("SHI (4) - "); break;
                case 5: System.out.print("GO (5) - "); break;
                case 6: System.out.print("ROKU (6) - "); break;
            }

            switch (dado2) {
                case 1: System.out.println(" ICHI (1)"); break;
                case 2: System.out.println(" NI (2)"); break;
                case 3: System.out.println(" SAN (3)"); break;
                case 4: System.out.println(" SHI (4)"); break;
                case 5: System.out.println(" GO (5)"); break;
                case 6: System.out.println(" ROKU (6)"); break;
            }

            if (chohan == 'a' && suma % 2 == 0 || chohan == 'b' && suma % 2 != 0) {
                dinero += apuesta - TASAS;
                System.out.println("¡Has ganado! tienes " + apuesta + " euros.");
                System.out.println("La casa se lleva " + TASAS + " euros en tasas.");

                System.out.println("¿Quieres salir? (s/n)");
                salir = sc.next().charAt(0);
            } else {
                dinero -= apuesta;
                System.out.println("¡Has perdido!");
                System.out.println("¿Quieres salir? (s/n)");
                salir = sc.next().charAt(0);
            }
        }
        
        if (dinero == 0)
            System.out.println("Te has quedado sin dinero. Se ha acabado el programa.");

        sc.close();
    }
}
