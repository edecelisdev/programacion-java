package ud06;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> lista = new LinkedList<>();

        for (int i = 1; i < 10; i++)
            lista.add(i);
        System.out.println(lista);

        System.out.println("Introduzca el índice del primer elemento a intercambiar:");
        int n1 = sc.nextInt();
        System.out.println("Introduzca el índice del segundo elemento a intercambiar:");
        int n2 = sc.nextInt();

        int aux = lista.get(n1);
        lista.set(n1, lista.get(n2));
        lista.set(n2, aux);
        System.out.println(lista);

        sc.close();
    }
}
