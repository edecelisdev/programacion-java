package retos;

import java.util.Scanner;

public class Reto134Corregido {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[4];
        String numero = "";

        while (!numero.equals("0")) {

            for (int i = 0; i < 4; i++) {
                numero = sc.next();

                if (numero.equals("0"))
                    break;
                
                int valor;
                switch (numero) {
                    case "J": valor = 11; break;
                    case "Q": valor = 12; break;
                    case "K": valor = 13; break;
                    case "A": valor = 14; break;
                    default: valor = Integer.parseInt(numero); break;
                }
                numeros[i] = valor;
            }
        }
        sc.close();
    }
}
