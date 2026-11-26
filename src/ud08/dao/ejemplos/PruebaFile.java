package ud08.dao.ejemplos;

import java.io.File;

public class PruebaFile {
    public static void main(String[] args) {
        File f = new File("libros.txt");
        System.out.println("Nombre: " + f.getName());
        System.out.println("Directorio padre: " + f.getParent());
        System.out.println("Ruta relativa: " + f.getPath());
        System.out.println("Ruta absoluta: " + f.getAbsolutePath());

        // Verifica si se puede leer y escribir
        System.out.println("¿Se puede leer? " + f.canRead());
        System.out.println("¿Se puede escribir? " + f.canWrite());

        // Tamaño del fichero
        System.out.println("Longitud en bytes: " + f.length() + " bytes");

        // Verifica si es un directorio o un fichero
        System.out.println("¿Es un fichero? " + f.isFile());
        System.out.println("¿Es un directorio? " + f.isDirectory());
    }
}
