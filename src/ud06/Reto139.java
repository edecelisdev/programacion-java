package ud06;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Reto139 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int num = sc.nextInt();
            String cadena = num + " ";
            if (num == 0)
                break;
            
            Set<Integer> set = new HashSet<>();
            int suma = 0;
            boolean cubifinito = false;
            boolean salir = false;
            boolean puedeMeter = true;
            if (num == 1) {
                cubifinito = true;
                salir = true;
            }
            while (!salir) {
                int dig = num % 10;
                suma += dig * dig * dig;
                num = num / 10;
                if (suma == 1) {
                    cadena += "- " + 1 + " ";
                    cubifinito = true;
                    salir = true;
                } else if (num == 0) {
                    cadena += "- " + suma + " ";
                    puedeMeter = set.add(suma);
                    num = suma;
                    suma = 0;
                }

                if (!puedeMeter) {
                    salir = true;
                }

            }

            System.out.println(cadena + "-> " + (cubifinito ? "cubinfinito." : "no cubinfinito."));
        }
    }
}
