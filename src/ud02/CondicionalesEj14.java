package ud02;
import java.util.Scanner;

public class CondicionalesEj14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dia = 05, mes = 10, anio = 2025;

        System.out.println("Introduzca un día (dd): ");
        int dd = sc.nextInt();
        System.out.println("Introduzca un mes (mm): ");
        int mm = sc.nextInt();
        System.out.println("Introduzca un año (aaaa): ");
        int aaaa = sc.nextInt();

        if (dia == dd && mes == mm && anio == aaaa) {
            System.out.println("La fecha coincide con el día de hoy (" + dia + " / " + mes + " / " + anio + ")");
        } else {
            System.out.println("La fecha NO coincide con el día de hoy (" + dia + " / " + mes + " / " + anio + ")");
        }

        sc.close();
    }
}
