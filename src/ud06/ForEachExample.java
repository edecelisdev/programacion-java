package ud06;

import java.util.ArrayList;
import java.util.List;

public class ForEachExample {
    public static void main(String[] args) {
        List<String> frutas = new ArrayList<>(
            List.of("Manzana", "Pera", "Naranja")
        );

        // Uso de expresión lambda
        frutas.forEach(fruta -> {
            System.out.println("Fruta: " + fruta);
        });

        // Uso de referencia a métodos
        frutas.forEach(System.out::println);
    }
}
