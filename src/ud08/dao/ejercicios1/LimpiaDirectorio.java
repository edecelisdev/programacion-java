package ud08.dao.ejercicios1;

import java.io.File;
import java.util.Scanner;

public class LimpiaDirectorio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre = sc.nextLine();
        File f = new File("nombre");
        
        int cont = 0;
        while (f.exists()) {
            if (f.getTotalSpace() == 0 || f.getName().contains("tmp")) {
                f.delete();
                cont++;
            }
                
            f = new File("nombre");
        }

        System.out.println("Se han eliminado " + cont + " ficheros.");
    }
}
