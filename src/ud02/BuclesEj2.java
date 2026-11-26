package ud02;
import java.util.Scanner;

public class BuclesEj2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, total = 0, suma = 0;

        do {
            System.out.println("Introduzca números: ");
            num = sc.nextInt();
            suma = suma + num;
            total++;
        } while (num != 0);
        
        total--;
        
        System.out.println("La suma de todos los números es " + suma + ", y la media es " + suma / total);

        sc.close();
    }
}
