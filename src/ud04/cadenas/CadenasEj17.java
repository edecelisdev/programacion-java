package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double precio = sc.nextDouble();
        String precioCad = precio + "";

        int coma = precioCad.indexOf('.');

        String euros = precioCad.substring(0, coma);
        String cent = precioCad.substring(coma + 1);

        System.out.println(euros + " euros y " + cent + " céntimos");
        
        sc.close();
    }
}
