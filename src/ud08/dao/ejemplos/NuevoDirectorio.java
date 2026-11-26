package ud08.dao.ejemplos;

import java.io.File;

public class NuevoDirectorio {
    public static void main(String[] args) {
        File nd = new File("nuevodirectorio");
        nd.mkdir();
        File f1 = new File("fichero1.txt");
        File f2 = new File("fichero2.txt");
        f1.renameTo(new File("fichero1nuevo.txt"));
        f2.delete();
    }
}
