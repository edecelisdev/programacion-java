package joel;

import java.util.Scanner;

public class MarchasBicicleta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int platos = sc.nextInt();
        int piniones = sc.nextInt();

        int[] nPlatos = new int[platos];
        int[] nPiniones = new int[piniones];

        for (int i = platos - 1; i >= 0; i--) {
            nPlatos[i] = sc.nextInt();
        }

        for (int i = piniones - 1; i >= 0; i--) {
            nPiniones[i] = sc.nextInt();
        }

        for (int i = 0; i < platos; i++) {
            for (int x = piniones - 1; x >= 0; x--) {
                System.out.println("(" + nPlatos[i] + "," + nPiniones[x] + ")");
            }
        }

        sc.close();
    }
}
