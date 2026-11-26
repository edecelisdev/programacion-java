package ud08.dao.ejemplos;

import java.io.FileWriter;
import java.io.IOException;

public class EscribirTextoFichero {
    public static void main(String[] args) {
        // Crea el String con la cadena XML
        String texto = "<Libros><Libro><Titulo>El capote </Titulo></Libro></Libros>";

        // Guarda en la variable el nombre del archivo que se creará
        String nombre = "libros.xml";
        FileWriter os = null;

        try {
            // Se creará un nuevo objeto FileWriter
            os = new FileWriter(nombre);
            for (int i = 0; i < texto.length(); i++) {
                os.write(texto.charAt(i));
            }
        } catch (IOException e) {
            System.err.println("Error al acceder al fichero");
        } finally {
            try {
                os.close();
            } catch (Exception e) {
                System.err.println("Error al acceder al fichero");
            }
        }
    }
}
