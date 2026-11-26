package ud02;
import java.util.Scanner;

public class Actividad4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca un número entero: ");
        int numUsuario = sc.nextInt();

        int num = 0;
        while (num <= numUsuario) {
            System.out.println(num);
            num = num + 1;
        }

        sc.close();
}
}
