package ud06;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetToListExample {
public static void main(String[] args) {
        // Crear un Set
        Set<String> set = new HashSet<>();

        // Añadir elementos al Set
        set.add("Manzana");
        set.add("Plátano");
        set.add("Cereza");
        set.add("Naranja");
        set.add("Uva");

        //Convertir el Set en un ArrayList
        List<String> list = new ArrayList<>(set);

        // Mostrar el contenido
        System.out.println("Contenido del ArrayList:");
        for (String fruta : list) {
            System.out.println(fruta);
        }
    }
}
