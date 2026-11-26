package ud06;

import java.util.ArrayList;
import java.util.List;

public class SubListExample2 {
    public static void main(String[] args) {
        List<String> lista = new ArrayList<>();
        lista.add("A");
        lista.add("B");
        lista.add("C");
        lista.add("D");
        lista.add("E");

        // Crear una sublista de índices 1 al 4 (excluyendo el 4)
        List<String> subLista = new ArrayList<>(lista.subList(1, 4));
        System.out.println("Sublista: " + subLista); // Salida: [B, C, D]

        // Modificar la sublista
        subLista.set(1, "Z");
        System.out.println("Sublista: " + subLista); // Salida: [B, Z, D]
        System.out.println("Lista original: " + lista); // Salida: [A, B, C, D, E]
    }
}
