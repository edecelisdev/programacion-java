package ud04.arrays;

import java.util.Scanner;

public class ArraysEj3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca 20 letras: ");
        char[] caracteres = new char[20];
        int contador = 0;
        String posiciones = "";
        
        for (int i = 0; i < caracteres.length; i++) {
            caracteres[i] = sc.next().charAt(0);
            if (caracteres[i] == 'a') {
                contador++;
                posiciones += Integer.toString(i) + ", ";
            }
        }

        System.out.println("Número de letras 'a' introducidas: " + contador);
        System.out.println("Índices: " + posiciones);
        sc.close();
    }
}
