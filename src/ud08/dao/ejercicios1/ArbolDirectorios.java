package ud08.dao.ejercicios1;

import java.io.File;
import java.util.Scanner;

public class ArbolDirectorios {
    public static void listar(String ruta) {
        System.out.println(new File(ruta).getName() + "/");
        listar(ruta, "");
    }

    private static void listar(String ruta, String sangria) {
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
        String rcad = sc.nextLine();
        listar(rcad);
        sc.close();
    }
}
