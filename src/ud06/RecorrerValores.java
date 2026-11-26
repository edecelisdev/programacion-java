package ud06;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class RecorrerValores {
    public static void main(String[] args) {
        Map<String, Integer> mapa = new HashMap<>();

        mapa.put("Manzanas", 5);
        mapa.put("Naranjas", 10);
        mapa.put("Plátanos", 3);

        // Recorrer el mapa por claves
        for (String clave : mapa.keySet()) {
            int valor = mapa.get(clave);
            System.out.println("Clave: " + clave + ", valor: " + valor);
        }
        // Recorrer los valores
        System.out.println("\nRecorriendo valores:");
        // Forma 1: Usando values() y for-each
        for (Integer valor : mapa.values()) {
            System.out.println("Valor: " + valor);
        }

        // Forma 2: Usando un iterador sobre values()
        System.out.println("\nRecorriendo valores con Iterator:");
        Iterator<Integer> iterador = mapa.values().iterator();
        while (iterador.hasNext()) {
            System.out.println("Valor: " + iterador.next());
        }

        // Forma 3: Usando forEach y referencia al método
        System.out.println("\nRecorriendo valores con forEach y operador \":\":");
        mapa.values().forEach(System.out::println);
    }
}
