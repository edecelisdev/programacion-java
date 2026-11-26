package ud06;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class PruebaRecorridoMapa {
    public static void main(String[] args) {
        Map<String, Integer> mapa = new HashMap<>();

        mapa.put("Uno", 1);
        mapa.put("Dos", 2);
        mapa.put("Tres", 3);

        // Recorrer las claves
        System.out.println("Recorriendo claves:");
        // Forma 1: Usando keySet() y for-each
        for (String clave : mapa.keySet()) {
            System.out.println("Clave: " + clave);
        }

        // Forma 2: Usando un iterador sobre keySet()
        System.out.println("\nRecorriendo clases con Iterator:");
        Iterator<String> iteradorClaves = mapa.keySet().iterator();

        while (iteradorClaves.hasNext()) {
            System.out.println("Clave: " + iteradorClaves.next());
        }
    }
}
