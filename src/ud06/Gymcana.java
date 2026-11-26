package ud06;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Gymcana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            // Leer el número de niños y la secuencia de eventos
            int numNinos = sc.nextInt();
            sc.nextLine ();
            String eventos = sc.nextLine();
            // Inicializar la cola con los niños iniciales
            Queue<Integer> cola = new LinkedList<>();
            for (int j = 1; j <= numNinos; j++) {
                cola.offer(j);
            }

            int siguienteNum = numNinos;

            // Procesar la secuencia de eventos
            for (char evento : eventos.toCharArray()) {
                if (evento == 'S') {
                    // Niño supera la prueba y sale de la cola
                    cola.poll();
                } else if (evento == 'N') {
                    // Niño falla y vuelve al final de la cola
                    int ninoQueFalla = cola.poll();
                    cola.offer(ninoQueFalla);
                } else if (evento == 'E') {
                    cola.offer(siguienteNum++);
                }
            }

            // Imprimir el niño a quien le toca la prueba después de los eventos
            System.out.println(cola.peek());
        }
        sc.close();
    }
}
