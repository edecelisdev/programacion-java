package ud02;

import java.util.Scanner;

public class Reto764 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int casos = sc.nextInt();
        int total = 0, anilladas, desanilladas;

        while (casos != 0) {

            total = 0;
            for (int i = 0; i < casos; i++) {
                anilladas = sc.nextInt();
                desanilladas = sc.nextInt();

                total += anilladas; total -= desanilladas;
            } 
            System.out.println(total);

            casos = sc.nextInt();
        }
         sc.close();
    }
}