package ud04.arrays;

import java.util.Scanner;

public class ProductoEscalar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] array1 = new int[3];
        int[] array2= new int[3];
        boolean cero = false;
        int suma = 0;

        for (int i = 0; i < array1.length; i++) {
            System.out.println("Introduzca el valor de la posición " + i + " del primer array:");
            array1[i] = sc.nextInt();  
            if (array1[i] == 0)  
                cero = true; 
        }

        for (int i = 0; i < array1.length; i++) {
            System.out.println("Introduzca el valor de la posición " + i + " del segundo array:");
            array2[i] = sc.nextInt(); 
            if (array2[i] == 0)  
                cero = true;
        }

        if (!cero) {
            for (int i = 0; i < 3; i++) {
                suma += (array1[i] * array2[i]);
            }
            System.out.println("El producto escalar de los vectores es: " + suma);
        } else
            System.out.println("Algún elemento de uno de los vectores es igual a 0");

        sc.close();
        
    }
}
