package ud02;
import java.util.Scanner;

public class PruebaSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime una calificación (1-10)");
        int calificacion = sc.nextInt();

        switch (calificacion) {
            case 10:
                System.out.println("¡Excelente!"); // Calificación perfecta
                break; // El "case" deja de leer hacia abajo
            case 9:
                System.out.println("¡Muy bien!"); // Calificación muy buena
                break;
            case 8: case 7: // Ambos comparten la misma acción
                System.out.println("¡Bien!"); // Calificación buena
                break;
            default:
                System.out.println("Puedes mejorar"); // Cualquier otra calificación
        }
        
        sc.close();
    }
}
