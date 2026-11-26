package ud02;

import java.util.Scanner;

public class Reto164 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int casos = sc.nextInt();

        for (int i = 0; i < casos; i++) {
            if (i == casos - 1) {
                
            }

            int a1 = sc.nextInt();
            int a2 = sc.nextInt();
            int b1 = sc.nextInt();
            int b2 = sc.nextInt();

            int base = b1 - a1;
            int altura = b2 - a2;
            int area = base * altura;
            System.out.println(area); 
        }

        sc.close();
    }
}
