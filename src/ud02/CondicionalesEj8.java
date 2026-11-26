package ud02;
import java.util.Scanner;

public class CondicionalesEj8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca una contraseña: ");
        int contrasenia = sc.nextInt();

        int contraseniaCorrecta = 1234;

        if (contrasenia == contraseniaCorrecta) {
            System.out.println("Has entrado al sistema.");
        } else {
            System.out.println("Error. Vuelve a intentarlo.");
        }
        sc.close();
    }
}
