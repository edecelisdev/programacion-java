package ud06;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>(List.of(3, 4, 2, 1, 5));
        Scanner sc = new Scanner(System.in);

        char decision = 0;

        while (decision != 'g') {

            System.out.println("Selecciona una opción:");
            System.out.println("a. Mostrar lista");
            System.out.println("b. Mostrar mayor, menor y media");
            System.out.println("c. Borrar un elemento en un índice concreto");
            System.out.println("d. Borrar un elemento de un valor concreto");
            System.out.println("e. Añadir un elemento al final");
            System.out.println("f. Cambiar valor de un elemento por su posición");
            System.out.println("g. Salir");

            decision = sc.next().charAt(0);

            switch (decision) {
                case 'a': {
                    System.out.println(lista);
                } break;
                
                case 'b': {
                    int mayor = 0, suma = 0, menor = Integer.MAX_VALUE;
                    double media = 0;

                    for (Integer n : lista) {
                        mayor = n > mayor ? n : mayor;
                        menor = n < menor ? n : menor;
                        suma += n;
                    }
                    media = (double) suma / lista.size();

                    System.out.println("Mayor: " + mayor);
                    System.out.println("Menor: " + menor);
                    System.out.println("Media: " + media);
                } break;

                case 'c': {
                    System.out.println("Indica el índice:");
                    int i = sc.nextInt();
                    lista.remove(i);
                } break;

                case 'd': {
                    System.out.println("Indica el valor:");
                    int valor = sc.nextInt();
                    lista.remove((Integer) valor);
                } break;

                case 'e': {
                    System.out.println("Indica el elemento a añadir:");
                    int n = sc.nextInt();
                    lista.add(n);
                } break;

                case 'f': {
                    System.out.println("Indica el índice del elemento a cambiar:");
                    int i = sc.nextInt();
                    lista.set(i, i);
                    
                } break;
            
                default:
                    break;
            }

            System.out.println();
        }

        sc.close();
    }
}
