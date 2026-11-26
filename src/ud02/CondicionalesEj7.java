package ud02;
import java.util.Scanner;

public class CondicionalesEj7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca una letra: ");
        char letra = sc.next().charAt(0);

        if (letra == 'L' || letra == 'M' || letra == 'X' || letra == 'J' || letra == 'V') {
            System.out.println("El día elegido es entre semana.");
        } else if (letra == 'S' || letra == 'D') {
            System.out.println("El día elegido es fin de semana.");
        } else {
            System.out.println("Error. Tiene que introducir una letra correspondiente a los días de la semana.");
        }

        sc.close();
    }
}
