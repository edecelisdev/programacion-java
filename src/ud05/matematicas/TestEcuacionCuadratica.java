package ud05.matematicas;

import java.util.Scanner;

public class TestEcuacionCuadratica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca a: ");
        int a = sc.nextInt();
        System.out.println("Introduzca b: ");
        int b = sc.nextInt();
        System.out.println("Introduzca c: ");
        int c = sc.nextInt();

        EcuacionCuadratica e1 = new EcuacionCuadratica(a, b, c);

        if (e1.getDiscriminante() > 0) {
            System.out.println("Raíces: " + e1.getRaiz1() + " y " + e1.getRaiz2());
        } else if (e1.getDiscriminante() == 0) {
            System.out.println("Raíz: " + e1.getRaiz1());
        } else
            System.out.println("La ecuación no tiene raíces reales.");
        
            sc.close();
    }
}
