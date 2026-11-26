package ud02;

import java.util.Scanner;

public class BuclesEj12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pago = 10, suma = 0;
        System.out.println("En el mes 1 ha pagado " + pago + " euros");

        for (int i = 2; i <= 20; i++) {
            pago = pago * 2;
            System.out.println("En el mes " + i + " ha pagado " + pago + " euros");
            suma = suma + pago;
        }

        System.out.println("Ha pagado en total " + suma);

        sc.close();
    }
}
