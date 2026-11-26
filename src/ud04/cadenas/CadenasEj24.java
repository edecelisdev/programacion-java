package ud04.cadenas;

import java.util.Scanner;

public class CadenasEj24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Producto:");
        String producto = sc.nextLine();
        System.out.println("Precio:");
        double precio = sc.nextDouble();
        System.out.println("Unidades");
        int unidades = sc.nextInt();

        
        sc.close();
    }
}
