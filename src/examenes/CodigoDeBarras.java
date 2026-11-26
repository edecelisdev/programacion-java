package examenes;

import java.util.Scanner;

public class CodigoDeBarras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            String ean = sc.nextLine();
            int longEan = ean.length();

            String eanSum = ean.substring(0, longEan - 1);;
            int longEanSum = eanSum.length();

            char ultimo = ean.charAt(longEan - 1);
            String stringUltimo = Character.toString(ultimo);
            int intUltimo = Integer.parseInt(stringUltimo);


            int suma = 0;

            for (int i = 1; i <= longEanSum; i++) {
                char c = eanSum.charAt(longEanSum - i);
                String numS = Character.toString(c);
                int num = Integer.parseInt(numS);

                if (i % 2 != 0) {
                    num *= 3;
                    suma += num;
                } else if (i % 2 == 0) {
                    num *= 1;
                    suma += num;
                }
            }

            int digitoComp = 10 - (suma % 10);
            
            if (digitoComp == intUltimo) {

            }
        }

    }
}
