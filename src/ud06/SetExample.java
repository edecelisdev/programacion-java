package ud06;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetExample {
    public static void main(String[] args) {
        // Crear un HashSet
        Set<String> set = new HashSet<>();

        // Añadir elementos al HashSet
        set.add("Manzana");
        set.add("Plátano");
        set.add("Cereza");
        set.add("Naranja");
        set.add("Uva");

        // 1. Recorrido con for-each
        System.out.println("Recorrido con for-each:");
        for (String fruta : set) {
            System.out.println(fruta);
        }

        // Recorrido con while e Iterator
        System.out.println("\nRecorrido con while e Iterator:");
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 3. Recorrido con forEach usando el operador ::
        System.out.println("\nRecorrido con forEach (usando ::):");
        set.forEach(System.out::println);
    }
}
