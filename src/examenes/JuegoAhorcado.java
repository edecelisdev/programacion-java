package examenes;

import java.util.Scanner;

public class JuegoAhorcado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("¡Bienvenido al juego del ahorcado!");
        System.out.println("Tu objetivo es adivinar la palabra secreta, ya sea letra por letra o en su totalidad");
        System.out.println("Cada vez que aciertes, la letra o la palabra completa se revelarán.");
        System.out.println("Pero ten cuidado: si te equivocas, perderás una oportunidad. Tienes un máximo de 6 intentos.");
        System.out.println("¡Mucha suerte, y que comience el desafío!");
        System.out.println("-----------------------------------------");

        int rondas = 0, rondasAc = 0;
        char decision = 0;

        while (decision != 'n') {
            boolean victoria = false;
            int intentos = 0;
            rondas++;
            System.out.println();
            System.out.println("Ronda " + rondas);
            System.out.println("-------");
            
            String pSecreta = AhorcadoAlumnos.damePalabraAleatoria();
            int longitudSecreta = pSecreta.length();

            String plantilla = "-";
            StringBuilder pProgreso = new StringBuilder(plantilla.repeat(longitudSecreta));

            while (intentos < 6) {
                intentos++;
                System.out.println();
                System.out.println("Ingrese una letra o la palabra a adivinar:");

                StringBuilder pIntento = new StringBuilder(sc.next());

                if (pIntento.toString().equalsIgnoreCase(pSecreta)) {
                    victoria = true;
                    break;
                } else if (pIntento.length() > 1) {
                    System.out.println("No es la palabra secreta. Llevas " + intentos + " intento(s): " + pProgreso);
                    continue;
                }

                char c = pIntento.charAt(0);
                
                for (int i = 0; i < longitudSecreta; i++) {
                    char c2 = pSecreta.charAt(i);
                    
                    if (Character.isUpperCase(c2) && Character.isLowerCase(c)) {
                        Character.toUpperCase(c);
                    } else if (Character.isLowerCase(c2) && Character.isUpperCase(c)) {
                        Character.toLowerCase(c);
                    }


                    

                    int indice = pSecreta.indexOf(c, i);
                    if (indice == i) {
                        pProgreso.setCharAt(indice, c);;
                    }
                }

                if (pProgreso.toString().equalsIgnoreCase(pSecreta)) {
                    victoria = true;
                    break;
                }
                    System.out.println("Intento " + intentos + ": " + pProgreso); 
            }

            if (victoria) {
                System.out.println("¡Enhorabuena! Adivinaste en " + intentos + " intento(s).");
                rondasAc++;
            } else {
                System.out.println("Se te han agotado los intentos. La palabra era: " + pSecreta);
            }

            System.out.println("¿Quieres volver a jugar?");
            decision = sc.next().charAt(0);
        }

        double porcAc = rondasAc / rondas * 100;

        System.out.println("-----------------------");
        System.out.println("Estadísticas del juego:");

        System.out.println("Rondas jugadas: " + rondas);
        System.out.println(String.format("Has acertado el %.2f%% de %d ronda(s)", porcAc, rondas));
        sc.close();
    }
}
