package retos;

import java.util.Scanner;

public class NoMeDaLaVida {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int casos = sc.nextInt();
            if (casos == 0)
                break;

            int segundos = 0;

            for (int i = 0; i < casos; i++) {
                int n = sc.nextInt();
                segundos += n;
            }
            int minutos = segundos / 60;
            int horas = minutos / 60;
            minutos = minutos % 60;
            segundos = segundos % 60;

            System.out.printf("%02d:%02d:%02d\n", horas, minutos, segundos);
        }
        sc.close();
    }
}
