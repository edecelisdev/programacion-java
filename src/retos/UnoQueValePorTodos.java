package retos;

import java.util.Scanner;

public class UnoQueValePorTodos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            int lado = sc.nextInt();
            long mayor = 0;
            long suma = 0;
            for (int j = 0; j < lado * lado; j++) {
                long num = sc.nextInt();
                mayor = num > mayor ? num : mayor;
                suma += num;
            }

            suma -= mayor;
            
            System.out.println(suma == mayor ? "SI" : "NO");
        }
        sc.close();
    }
}
