package examenes;

import java.util.Random;
import java.util.Scanner;

public class ApuestaRealCorregido {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        final int OBJETIVO = 70;
        final String JUGADOR = "Príncipe Enrique";
        int puntosPartida = 0;
        int ronda = 0;
        System.out.println("JUEGO APUESTA REAL");
        boolean finPartida = false;
        int tirada = 0;
        int unTrece = 0, dosTreces = 0, pMax = 0, rondaExitosa = 0;

        while (!finPartida) {  // Bucle de la partida
            ronda++;
            System.out.println("---- RONDA " + ronda + " ----");
            boolean finRonda = false;
            int puntosRonda = 0;

            while (!finRonda) {  // Bucle de la ronda
                tirada++;
                int carta1 = rd.nextInt(13) + 1; 
                int carta2 = rd.nextInt(13) + 1;
                System.out.println("Roba cartas : " + carta1 + " y " + carta2);
                
                if (carta1 == 13 && carta2 == 13) { // Termina la ronda
                    finRonda = true;
                    puntosPartida = 0;
                    puntosRonda = 0;
                    System.out.println("Dos reyes (13). Pierdes los puntos de la partida.");
                } else if (carta1 == 13 || carta2 == 13) { // Termina la ronda
                    finRonda = true;
                    puntosRonda = 0;
                    System.out.println("Un rey (13). Pierdes los puntos de esta ronda.");
                } else { // Sigue la ronda
                    rondaExitosa++;
                    int sumaCartas = carta1 + carta2;
                    puntosRonda += sumaCartas;

                    pMax = Math.max(puntosRonda, pMax);

                    if (puntosRonda + puntosPartida >= OBJETIVO) {
                        finRonda = true;
                        finPartida = true;
                        System.out.println("Has superado el objetivo de " + OBJETIVO + " puntos");
                    } else {
                        System.out.println("¿Quieres plantarte (p) o seguir robando (s)?");
                        char opcion = sc.nextLine().toLowerCase().charAt(0);
                        if (opcion == 'p') {
                            puntosPartida += puntosRonda;
                            finRonda = true;
                        }
                    }

                }
            }
            if (!finPartida)
                System.out.println("PUNTUACIÓN TOTAL: " + puntosPartida);
        }

         // Redondeo de variables promedio y porcentaje
        double promedio = (double) puntosPartida / ronda;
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
        System.out.println(JUGADOR + " has alcanzado " + puntosPartida + " puntos en " + ronda + " rondas.");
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
