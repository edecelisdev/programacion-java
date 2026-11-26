package retos;

import java.util.Scanner;

public class PoniendoLaMesa {

    public static int paseos(int copas, boolean hermano) {
        if (copas <= 0)
            return 0;
        return copas % 2 == 0 && hermano ? 
        1 + paseos(copas - 2, !hermano) :
        1 + paseos(copas - 1, hermano);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()) {
            int copas = sc.nextInt();

            if (copas == 0)
                break;

            System.out.println(paseos(copas, true));

        }
        sc.close();
    }
}
