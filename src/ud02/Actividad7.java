package ud02;
import java.util.Scanner;

public class Actividad7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, total = 0;
        double suma = 0;

        do {
            System.out.println("Introduzca números enteros: ");
            num = sc.nextInt();
            total++;
            suma = (double) suma + num;
        } while (num != 0);

        total--; // Restar 1 para no contar el 0 final.
        
        if (total != 0) {
            System.out.println("Media de los números: " + suma / total);
            System.out.println("Total de números introducidos: " + total);
        } else {
            System.out.println("Media de los números: 0");
            System.out.println("Total de números introducidos: 0");
        }
        
        sc.close();
    }
}
