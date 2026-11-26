package joel;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class AfinandoElArpa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String entrada = sc.nextLine();

        String[] array = new String[entrada.length()];
        
        int j = 0;
        String cuerdas = "";
        for (int i = 0; i < entrada.length(); i++) {
            char c = entrada.charAt(i);
            String valor = c + "";
            if (c >= 'A' && c <= 'Z') {
                cuerdas = cuerdas + c;
                array[j] = cuerdas;
            } else if (c == '+' || c == '-') {
                j += 1;
                array[j] = valor;
            } else {
                j += 1;
                array[j] = valor;
                j+= 1;
                cuerdas = "";
            }
        }

        System.out.println(Arrays.toString(array));

        int c = 0;
        String uno = "";
        String dos = "";
        int tres = 0;
        for (int i = 0; i < array.length; i++) {
            int alt = i % 3;
            c++;
            if (alt == 0) {
                uno = array[i];
            } else if (alt == 1) {
                dos = array[i];
            } else {
                tres = Integer.parseInt(array[i]);
            }

            if (c == 3) {
                System.out.println(uno + " " + dos + " " + tres);
            }
        }
    }
}
