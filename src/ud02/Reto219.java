package ud02;

import java.util.Scanner;

public class Reto219 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int veces = sc.nextInt();

        for (int i = 0; i < veces; i++) {
           int par = 0;
           int nDecimos = sc.nextInt();
           for (int x = 0; x < nDecimos; x++) {
            int nCadaDecimo = sc.nextInt();
           
            if (nCadaDecimo % 2 == 0) {
                par++;
            }
           }
        System.out.println(par);
        }


        sc.close();
    }
}
