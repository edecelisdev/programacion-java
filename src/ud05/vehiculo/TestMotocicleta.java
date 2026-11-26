package ud05.vehiculo;

import java.util.Scanner;

public class TestMotocicleta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce los caballos de la motocicleta 1:");
        int cab = sc.nextInt();

        System.out.println("Introduce la velocidad máxima de la motocicleta 1:");
        int vel = sc.nextInt();

        String mat;

        do {
            System.out.println("Introduce la matrícula de la motocicleta 2:");
            mat = sc.next();

            if (!Motocicleta.esMatriculaValida(mat)) {
                System.out.println("Matrícula no válida. Vuelve a intentarlo.");
            }

        } while (!Motocicleta.esMatriculaValida(mat));

        Motocicleta m1 = new Motocicleta(cab, vel, "1234XXXX");
        Motocicleta m2 = new Motocicleta(mat);



        System.out.println(m1);
        System.out.println(m2);

        sc.close();
    }
}
