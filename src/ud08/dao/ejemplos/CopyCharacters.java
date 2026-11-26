package ud08.dao.ejemplos;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopyCharacters {
    public static void main(String[] args) {
        FileReader is = null;
        FileWriter os = null;

        try {
            is = new FileReader("biblioteca.xml");
            os = new FileWriter("biblioteca_copy.xml");

            int c;
            while ((c = is.read()) != -1) {
                os.write(c);
            }
        } catch (FileNotFoundException e1) {
            System.err.println("Archivo inexistente");
        } catch (IOException e2) {
            System.err.println("Error de acceso al archivo");
        } finally {
            try { if (is != null) is.close();
            } catch (IOException e3) {
                System.err.println("Error al cerrar el primer archivo");}
            try { if (os != null) os.close();
            } catch (IOException e4) {
                System.err.println("Error al cerrar el segundo archivo");}
        }
    }
}
