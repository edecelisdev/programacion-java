package ud02;

import java.util.Scanner;

public class Reto245 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int personajes;
        personajes = sc.nextInt();

        while (personajes != 0) {
            
            int primero = sc.nextInt();
            boolean esDalton = true;

            for (int i = 1; i < personajes; i++){
                int siguiente = sc.nextInt();
                if (siguiente <= primero)
                    esDalton = false;
                primero = siguiente;
            }

            System.out.println(esDalton ? "DALTON" : "DESCONOCIDOS");

            personajes = sc.nextInt();
        }
        sc.close();
    }
}
