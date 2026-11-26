package ud08.dao.ejercicios1;

import java.io.File;
import java.util.Scanner;

public class BuscaFicheros {

    public static void listar(String ruta, String extension) {
        listar(ruta, "", extension);
    }
    
    private static void listar(String ruta, String sangria, String extension) {
        File f = new File(ruta);
        sangria = sangria + "  ";
        File[] archivos = f.listFiles();

        for (File file : archivos) {
            if (file.isDirectory()) {
                System.out.println(sangria + "[DIR] " + file.getName() + "/");
                listar(file.getAbsolutePath(), sangria);
            } else 
                System.out.println(sangria + "[FILE] " + file.getName());
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cad = sc.nextLine();


    }
}
