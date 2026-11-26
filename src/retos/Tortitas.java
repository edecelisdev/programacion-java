package retos;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Tortitas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            Deque<Integer> pila = new ArrayDeque<>();

            while (sc.hasNextInt()) {
                int tortita = sc.nextInt();

                if (tortita == -1)
                    break;    

                pila.push(tortita);
            }

            int nVueltas = sc.nextInt();

            if (pila.size() == 0)
                break;

            for (int i = 0; i < nVueltas; i++) {
                List<Integer> listaTortitas = new ArrayList<>();
                int tortitasVuelta = sc.nextInt();

                for (int j = 0; j < tortitasVuelta; j++) {
                    listaTortitas.add(pila.pop());
                }

                for (Integer t : listaTortitas) {
                    pila.push(t);
                }
            }

            System.out.println(pila.peek());
            sc.close();
        }
    }
}
