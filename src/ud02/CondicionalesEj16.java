package ud02;
import java.util.Scanner;

public class CondicionalesEj16 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el número de alumnos: ");
        int alumnos = sc.nextInt();

        double costoAlumno = 0;
        double pagoCompania = 0;

        if (alumnos >= 100) {
            costoAlumno = 65;
            pagoCompania = alumnos * costoAlumno;
        } else if (alumnos >= 50 && alumnos <= 99) {
            costoAlumno = 70;
            pagoCompania = alumnos * costoAlumno;
        } else if (alumnos >= 30 && alumnos <= 49) {
            costoAlumno = 95;
            pagoCompania = alumnos * costoAlumno;
        } else if (alumnos < 30) {
            pagoCompania = 4000;
            costoAlumno = pagoCompania / alumnos;
        }

        System.out.println("Pago total a la compañía: " + pagoCompania + " euros");
        System.out.println("Cada alumno debe pagar: " + costoAlumno + " euros");

        sc.close();
    }
}
