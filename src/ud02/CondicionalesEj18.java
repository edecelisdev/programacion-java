package ud02;
import java.util.Scanner;

public class CondicionalesEj18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Lanza un dado de seis caras y escribe el resultado: ");
        int cara = sc.nextInt();
        
        if (cara < 1 || cara > 6) {
            System.out.println("ERROR: número incorrecto.");
        } else {
            switch (cara) {
                case 1: System.out.println("SEIS"); break;
                case 2: System.out.println("CINCO"); break;
                case 3: System.out.println("CUATRO"); break;
                case 4: System.out.println("TRES"); break;
                case 5: System.out.println("DOS"); break;
                case 6: System.out.println("UNO"); break;
            }

        }
        sc.close();
    }
}
