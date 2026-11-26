package ud06;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorExample {
    public static void main(String[] args) {
        // Crear un ArrayList y añadir elementos
        List<String> lista = new ArrayList<>(
            List.of("Manzana", "Pera", "Naranja")
        );

        // Crea un Iterator para recorrer el ArrayList
        Iterator<String> iterador = lista.iterator();

        // Recorrer el ArrayList con el Iterator
        while (iterador.hasNext()) {
            String elemento = iterador.next();
            System.out.println(elemento);
        }
    }
}
