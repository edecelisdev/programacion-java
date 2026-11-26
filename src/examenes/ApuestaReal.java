package examenes;

import java.util.Random;
import java.util.Scanner;

public class ApuestaReal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        // Explicación del juego
        System.out.println("=== Juego: APUESTA REAL ===");
        System.out.println("Objetivo: Alcanzar 70 puntos.");

        System.out.println("Reglas:");
        System.out.println("-Cada ronda robas 2 cartas (1-13)");
        System.out.println("-Si sale un 13 en alguna carta, pierdes los puntos de la ronda");
        System.out.println("-Si salen dos 13, puerdes todos tus puntos acumulados.");
        System.out.println("Puedes plantarte o seguir robando cartas para acumular puntos.");

        // Inicialización de variables y constantes
        int ronda = 0, tirada = 0, unTrece = 0, dosTreces = 0, pMax = 0, rondaExitosa = 0;
        final int VALOR_OBJ = 70;
        final String NOMBRE = "Príncipe Enrique";
        int carta1 = 0, carta2 = 0, puntos = 0;

        // Inicio del juego
        while (puntos < VALOR_OBJ) {

            char decision = 0;
            ronda++;
            System.out.println("");
            System.out.println("---- RONDA " + ronda + " ----");
            int puntosRonda = 0;

            while (decision != 'p') {

                tirada++;
                carta1 = rd.nextInt(13) + 1;
                carta2 = rd.nextInt(13) + 1; 

                System.out.println("Roba cartas: " + carta1 + " y " + carta2);

                if (carta1 == 13 && carta2 == 13) {
                    System.out.println("¡Dos 13! Pierdes todos tus puntos acumulados");
                    puntos = 0;
                    puntosRonda = 0;
                    dosTreces++;
                    break;
                } else if (carta1 == 13 || carta2 == 13) {
                    System.out.println("¡Un 13 (rey)! Pierdes los puntos de esta ronda");
                    puntosRonda = 0;
                    unTrece++;
                    break;
                } else {
                    puntosRonda = puntosRonda + carta1 + carta2;
                    System.out.println("Puntos acumulados en esta ronda: " + puntosRonda);
                }

                if (pMax < puntosRonda) {
                    pMax = puntosRonda;
                }

                if (puntos + puntosRonda >= VALOR_OBJ) {
                    break;
                }

                System.out.println("¿Quieres plantarte (p) o seguir jugando (s)?");

                decision = sc.next().charAt(0);

            }

            puntos += puntosRonda;
            System.out.println("PUNTUACIÓN TOTAL: " + puntos);

            if (puntosRonda > 0)
                rondaExitosa++;
        }

        System.out.println("¡Has alcanzado el objetivo de 70 puntos!");

        // Redondeo de variables promedio y porcentaje
        double promedio = (double) puntos / ronda;
        double promedioMult = promedio * 100;
        double promedioRed = Math.round(promedioMult);
        double promedioFinal = promedioRed / 100;

        double porcentaje = (double) rondaExitosa / ronda * 100;
        double porcentajeMult = porcentaje * 100;
        double porcentajeRed = Math.round(porcentajeMult);
        double porcentajeFinal = porcentajeRed / 100;

        // Mensajes finales
        System.out.println("");
        System.out.println("=== FIN DE LA PARTIDA ===");
        System.out.println(NOMBRE + " has alcanzado " + puntos + " puntos en " + ronda + " rondas.");
        System.out.println("Tiradas totales: " + tirada);
        System.out.println("Veces que salió un 13: " + unTrece);
        System.out.println("Veces que salieron dos 13: " + dosTreces);
        System.out.println("Puntos máximos en una ronda: " + pMax);
        System.out.println("Promedio de puntos por ronda: " + promedioFinal);
        System.out.println("Porcentaje de rondas exitosas: " + porcentajeFinal + "%");
        System.out.println("¡Has terminado el juego Apuesta Real!");

        sc.close();
    }
}
