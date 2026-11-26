package ud02;
import java.util.Scanner;

public class CondicionalesEj19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduzca el día de la semana (del 1 al 7): ");
        int dia = sc.nextInt();
                
        if (dia < 1 || dia > 8) {
            System.out.println("ERROR: número incorrecto.");
        } else {
            switch (dia) {
                        case 1: System.out.println("Lunes."); break;
                        case 2: System.out.println("Martes"); break;
                        case 3: System.out.println("Miércoles."); break;
                        case 4: System.out.println("Jueves."); break;
                        case 5: System.out.println("Viernes."); break;
                        case 6: System.out.println("Sábado."); break;
                        case 7: System.out.println("Domingo."); break;
                    }
        }

        sc.close();
    }
}
